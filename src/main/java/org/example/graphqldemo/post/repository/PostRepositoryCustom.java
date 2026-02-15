package org.example.graphqldemo.post.repository;

import org.example.graphqldemo.post.entity.Post;

import java.util.List;

/**
 * 게시글 커스텀 레포지토리 인터페이스.
 *
 * <p>Spring Data JPA의 기본 쿼리 메서드로 표현하기 어려운
 * Querydsl 기반의 동적/복합 쿼리를 정의한다.</p>
 *
 * @see PostRepositoryCustomImpl
 */
public interface PostRepositoryCustom {

    /**
     * 활성 상태인 게시글을 작성자 정보와 함께 조회한다.
     *
     * <p>게시글과 작성자 모두 삭제되지 않은({@code delYn = "N"}) 데이터만 조회하며,
     * fetch join을 통해 N+1 문제를 방지한다.
     * 결과는 게시글 ID 오름차순으로 정렬된다.</p>
     *
     * @return 활성 상태인 게시글 목록 (작성자 정보 포함)
     */
    List<Post> findAllActiveWithMember();
}
