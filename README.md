# graphql-demo-diff

REST API와 GraphQL API를 동일한 비즈니스 로직(module-core) 위에서 비교 구현한 멀티 모듈 프로젝트.

## 기술 스택

- Java 25, Spring Boot 4.0.3, Spring for GraphQL
- JPA (Hibernate), H2 Database (file mode)
- Bean Validation, Lombok
- Gradle 멀티 모듈

## 모듈 구조

```
graphql-demo-diff/
├── module-core          # 공통 엔티티, DTO, 서비스, 리포지토리, 에러 처리
├── module-rest          # REST API (port 8080)
├── module-graphql       # GraphQL API (port 8081)
├── build.gradle         # 루트 빌드 스크립트 (공통 의존성)
└── settings.gradle
```

### module-core

엔티티(`Member`, `Post`), DTO, 서비스, 리포지토리를 공통으로 관리한다. REST/GraphQL 모듈이 이 모듈에 의존한다.

### module-rest

Spring MVC 기반 REST 컨트롤러. `GlobalExceptionHandler`로 일관된 에러 응답을 반환한다.

### module-graphql

Spring for GraphQL 기반 컨트롤러. 스키마는 도메인별로 분리하여 관리한다.

```
resources/graphql/
└── member/
    ├── queries.graphqls
    ├── mutations.graphqls
    └── types.graphqls
```

## 빌드 및 실행

```bash
# 빌드
./gradlew clean build

# REST 모듈 실행 (port 8080)
./gradlew :module-rest:bootRun

# GraphQL 모듈 실행 (port 8081)
./gradlew :module-graphql:bootRun
```

## API 명세

### 회원 API

| 기능 | REST | GraphQL |
|------|------|---------|
| 목록 조회 | `GET /api/members` | `query { members { ... } }` |
| 생성 | `POST /api/members` | `mutation { createMember(input: { ... }) { ... } }` |
| 수정 | `PUT /api/members/{id}` | `mutation { updateMember(id: ID!, input: { ... }) { ... } }` |
| 삭제 | `DELETE /api/members/{id}` | `mutation { deleteMember(id: ID!) }` |

### REST 요청/응답 예시

**회원 생성**
```bash
curl -X POST http://localhost:8080/api/members \
  -H "Content-Type: application/json" \
  -d '{"name":"홍길동","email":"hong@example.com","password":"pass1234","birth":"1990-01-15"}'
```

**응답 (201 Created)**
```json
{
  "id": 1,
  "name": "홍길동",
  "email": "hong@example.com",
  "birth": "1990-01-15",
  "createdAt": "2025-01-01T00:00:00",
  "updatedAt": "2025-01-01T00:00:00"
}
```

### GraphQL 요청/응답 예시

**회원 생성**
```graphql
mutation {
  createMember(input: {
    name: "홍길동"
    email: "hong@example.com"
    password: "pass1234"
    birth: "1990-01-15"
  }) {
    id name email birth createdAt updatedAt
  }
}
```

### 에러 응답

**REST (JSON)**
```json
{
  "code": "DUPLICATE_EMAIL",
  "message": "이미 존재하는 이메일입니다",
  "timestamp": "2025-01-01T00:00:00"
}
```

**GraphQL (표준 errors)**
```json
{
  "errors": [{
    "message": "이미 존재하는 이메일입니다",
    "extensions": { "classification": "DUPLICATE_EMAIL" }
  }]
}
```

| 에러 코드 | 설명 | REST 상태 |
|-----------|------|----------|
| `INVALID_INPUT` | 유효성 검증 실패 | 400 |
| `DUPLICATE_EMAIL` | 이메일 중복 | 409 |
| `RESOURCE_NOT_FOUND` | 리소스 없음 | 404 |
| `INTERNAL_SERVER_ERROR` | 서버 내부 오류 | 500 |

## 주요 설계

- **Soft Delete**: `BaseEntity.delYn` 필드로 논리 삭제 (`"N"` / `"Y"`)
- **이메일 중복 체크**: 생성 시 전체 검사, 수정 시 본인 제외 검사 (`existsByEmailAndIdNot`)
- **Bean Validation**: `module-core` DTO에서 공통 검증, 한국어 에러 메시지
- **SQL 로깅**: Hibernate SQL + 바인드 파라미터 로그 활성화
- **에러 로깅**: ExceptionHandler에서 warn(비즈니스/검증) / error(미처리 예외) 레벨로 기록

## 테스트

각 모듈의 `src/main/resources/member-api.http` 파일에 IntelliJ HTTP Client용 테스트 케이스가 준비되어 있다.

- H2 Console: http://localhost:8080/h2-console (REST) / http://localhost:8081/h2-console (GraphQL)
- GraphiQL: http://localhost:8081/graphiql
