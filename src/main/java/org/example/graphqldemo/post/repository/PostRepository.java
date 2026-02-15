package org.example.graphqldemo.post.repository;

import org.example.graphqldemo.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 게시글 엔티티에 대한 데이터 접근 레포지토리 인터페이스.
 *
 * <p>Spring Data JPA의 {@link JpaRepository}를 통한 기본 CRUD 연산과
 * {@link PostRepositoryCustom}을 통한 Querydsl 기반 커스텀 쿼리를 함께 제공한다.</p>
 *
 * @see Post
 * @see PostRepositoryCustom
 */
public interface PostRepository extends JpaRepository<Post, Long>, PostRepositoryCustom {
}
