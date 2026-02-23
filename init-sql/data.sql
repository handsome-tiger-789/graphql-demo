-- ===========================================
-- Member 더미 데이터
-- ===========================================

-- 일반 회원
INSERT INTO member (name, email, password, birth, del_yn, created_at, updated_at)
VALUES ('홍길동', 'hong@example.com', 'password123', '1990-05-15', 'N', NOW(), NULL);

INSERT INTO member (name, email, password, birth, del_yn, created_at, updated_at)
VALUES ('김영희', 'kim@example.com', 'password123', '1995-11-20', 'N', NOW(), NULL);

INSERT INTO member (name, email, password, birth, del_yn, created_at, updated_at)
VALUES ('이철수', 'lee@example.com', 'password123', '1988-03-08', 'N', NOW(), NULL);

-- 탈퇴한 회원
INSERT INTO member (name, email, password, birth, del_yn, created_at, updated_at)
VALUES ('박탈퇴', 'park@example.com', 'password123', '2000-01-01', 'Y', NOW(), NULL);

-- 최근 가입 회원 (수정 이력 있음)
INSERT INTO member (name, email, password, birth, del_yn, created_at, updated_at)
VALUES ('최신입', 'choi@example.com', 'password123', '1998-07-22', 'N', '2025-01-01 10:00:00', '2025-06-01 15:30:00');

-- ===========================================
-- Post 더미 데이터
-- ===========================================

-- 홍길동의 게시글 (일반, 조회수 높음)
INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (1, '첫 번째 게시글입니다', '안녕하세요! 첫 게시글 내용입니다.', 150, 'N', NOW(), NULL);

INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (1, '두 번째 게시글', '두 번째 게시글 내용입니다. 많은 관심 부탁드립니다.', 320, 'N', NOW(), NOW());

-- 김영희의 게시글 (조회수 0)
INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (2, '김영희의 일상', '오늘 하루도 화이팅!', 0, 'N', NOW(), NULL);

-- 이철수의 게시글 (삭제된 게시글)
INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (3, '삭제된 게시글', '이 게시글은 삭제 처리되었습니다.', 45, 'Y', NOW(), NOW());

-- 이철수의 게시글 (일반)
INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (3, '개발 공부 기록', 'Spring Boot와 GraphQL을 공부하고 있습니다.', 88, 'N', NOW(), NULL);

-- 탈퇴 회원의 게시글
INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (4, '탈퇴 회원의 게시글', '탈퇴한 회원이 작성했던 게시글입니다.', 12, 'N', NOW(), NULL);

-- 최신입의 게시글 (긴 본문)
INSERT INTO post (member_id, title, content, view_count, del_yn, created_at, updated_at)
VALUES (5, 'GraphQL vs REST API 비교', 'GraphQL은 클라이언트가 필요한 데이터만 요청할 수 있다는 장점이 있습니다. REST API는 엔드포인트별로 고정된 응답을 반환하지만, GraphQL은 단일 엔드포인트에서 유연한 쿼리가 가능합니다. 오버페칭과 언더페칭 문제를 해결할 수 있어 모바일 환경에서 특히 유용합니다.', 210, 'N', '2025-06-01 15:30:00', NULL);
