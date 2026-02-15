# GraphQL Demo

REST API와 GraphQL을 동시에 제공하는 Spring Boot 데모 프로젝트.
같은 데이터를 REST와 GraphQL 두 가지 방식으로 조회하며, 각 방식의 차이를 비교할 수 있다.

## 기술 스택

- Java 25
- Spring Boot 4.0.2
- Spring for GraphQL
- Spring Data JPA
- QueryDSL 5.1.0
- H2 Database (파일 기반)
- Lombok
- Gradle

## 의존성

| 라이브러리 | 버전 | 스코프 | 설명 |
|---|---|---|---|
| spring-boot-starter-web | 4.0.2 | implementation | REST API (내장 Tomcat) |
| spring-boot-starter-graphql | 4.0.2 | implementation | Spring for GraphQL |
| spring-boot-starter-data-jpa | 4.0.2 | implementation | JPA + Hibernate |
| querydsl-jpa | 5.1.0 | implementation | QueryDSL JPA (Jakarta) |
| querydsl-apt | 5.1.0 | annotationProcessor | QueryDSL Q-class 코드 생성 |
| jakarta.annotation-api | 3.0.0 | annotationProcessor | Jakarta 어노테이션 처리 |
| jakarta.persistence-api | 3.2.0 | annotationProcessor | Jakarta Persistence 처리 |
| lombok | 1.18.42 | compileOnly | 보일러플레이트 코드 제거 |
| h2 | 2.4.240 | runtimeOnly | 인메모리 데이터베이스 |
| spring-boot-h2console | 4.0.2 | runtimeOnly | H2 웹 콘솔 |
| spring-boot-starter-test | 4.0.2 | testImplementation | 테스트 프레임워크 |
| junit-platform-launcher | 6.0.2 | testRuntimeOnly | JUnit 테스트 실행기 |

## ERD

```
┌──────────────────┐       ┌──────────────────┐
│      Member      │       │       Post       │
├──────────────────┤       ├──────────────────┤
│ id (PK)          │──┐    │ id (PK)          │
│ name             │  │    │ member_id (FK)   │──┘
│ email            │  │    │ title            │
│ password         │  └───>│ content (TEXT)    │
│ birth            │       │ view_count       │
│ del_yn           │       │ del_yn           │
│ created_at       │       │ created_at       │
│ updated_at       │       │ updated_at       │
└──────────────────┘       └──────────────────┘
        1            :            N
```

- `del_yn`: 소프트 삭제 플래그 (`N`: 활성, `Y`: 삭제)
- 모든 조회 API는 `del_yn = 'N'`인 데이터만 반환
- 게시글 조회 시 탈퇴한 회원(`del_yn = 'Y'`)의 게시글도 제외

## 프로젝트 구조

```
src/main/java/org/example/graphqldemo/
├── global/
│   ├── config/          QuerydslConfig
│   ├── entity/          BaseEntity (delYn, createdAt, updatedAt)
│   ├── exception/       ErrorCode, CustomException, GlobalExceptionHandler
│   └── response/        ApiResponse
├── member/
│   ├── entity/          Member
│   ├── repository/      MemberRepository (JPA)
│   ├── service/         MemberService
│   ├── dto/             MemberResponse, MemberDto
│   └── controller/      MemberController (REST), MemberGraphqlController
└── post/
    ├── entity/          Post
    ├── repository/      PostRepository, PostRepositoryCustom (QueryDSL)
    ├── service/         PostService
    ├── dto/             PostResponse, PostDto
    └── controller/      PostController (REST), PostGraphqlController
```

### 리포지토리 전략

| 도메인 | 방식 | 이유 |
|--------|------|------|
| Member | JPA 쿼리 메서드 | 단순 조건 조회 (join 불필요) |
| Post   | QueryDSL | Member fetch join으로 N+1 문제 방지 |

## 실행

```bash
./gradlew bootRun
```

## API

### REST API

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/api/members` | 회원 목록 조회 |
| GET | `/api/posts` | 게시글 목록 조회 (작성자 정보 포함) |

**응답 형식**

```json
{
  "status": 200,
  "message": "SUCCESS",
  "data": [...]
}
```

### GraphQL

- Endpoint: `POST /graphql`
- GraphiQL: http://localhost:8080/graphiql

**스키마**

```graphql
type Query {
    members: [Member!]!
    posts: [Post!]!
}

type Member {
    id: ID!
    name: String!
    email: String!
    birth: String!
    createdAt: String!
}

type Post {
    id: ID!
    title: String!
    content: String!
    viewCount: Int!
    createdAt: String!
    member: Member!
}
```

**쿼리 예시**

```graphql
# 게시글 + 작성자 이름만 조회
{
  posts {
    id
    title
    member { name }
  }
}

# 게시글만 조회 (member 제외)
{
  posts {
    id
    title
    viewCount
  }
}
```

## REST vs GraphQL 비교

| | REST | GraphQL |
|---|---|---|
| 엔드포인트 | 리소스별 URL | 단일 `/graphql` |
| 응답 필드 | 고정 | 클라이언트가 선택 |
| 오버페칭 | 발생 가능 | 필요한 필드만 요청 |
| 중첩 관계 | 별도 API 또는 플랫 구조 | 쿼리에서 중첩 탐색 |

이 프로젝트에서의 예시:
- REST `/api/posts` 응답에는 `memberId`, `memberName`이 항상 포함
- GraphQL에서는 `member` 필드를 요청하지 않으면 회원 정보 없이 게시글만 반환

## 데이터베이스

- H2 파일 기반 DB (`./data/graphql-demo.mv.db`)
- `ddl-auto: update` — 엔티티 변경 시 스키마 자동 반영, 기존 데이터 유지
- `sql.init.mode: never` — `data.sql` 자동 실행 안 함

### 초기 데이터 설정

최초 실행 시 테이블만 생성되고 데이터는 비어 있다. `data.sql`의 내용을 H2 콘솔이나 IntelliJ Database에서 직접 실행해야 한다.

1. 앱 실행
2. H2 콘솔(http://localhost:8080/h2-console) 또는 IntelliJ Database 접속
   - JDBC URL: `jdbc:h2:file:{프로젝트 절대경로}/data/graphql-demo;AUTO_SERVER=TRUE`
   - User: `sa` / Password: (없음)
3. `src/main/resources/data.sql` 내용을 복사하여 실행

이후 재시작해도 데이터는 유지된다.

## 기타

- H2 콘솔: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:file:./data/graphql-demo`)
- HTTP 테스트 파일: `http/` 디렉터리 (IntelliJ HTTP Client)
