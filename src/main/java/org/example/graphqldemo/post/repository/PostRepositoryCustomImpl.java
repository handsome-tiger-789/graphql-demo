package org.example.graphqldemo.post.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.post.entity.Post;

import java.util.List;

import static org.example.graphqldemo.member.entity.QMember.member;
import static org.example.graphqldemo.post.entity.QPost.post;

/**
 * {@link PostRepositoryCustom}의 Querydsl 기반 구현체.
 *
 * <p>{@link JPAQueryFactory}를 사용하여 타입 세이프한 동적 쿼리를 작성한다.
 * Spring Data JPA의 커스텀 레포지토리 구현 규약에 따라
 * 인터페이스명 + "Impl" 접미사를 사용한다.</p>
 *
 * @see PostRepositoryCustom
 * @see JPAQueryFactory
 */
@RequiredArgsConstructor
public class PostRepositoryCustomImpl implements PostRepositoryCustom {

    /** Querydsl 쿼리 생성을 위한 팩토리 */
    private final JPAQueryFactory queryFactory;

    /**
     * {@inheritDoc}
     *
     * <p>Querydsl을 사용하여 게시글과 작성자를 inner join + fetch join으로 조회한다.
     * 게시글({@code post.delYn = "N"})과 작성자({@code member.delYn = "N"}) 모두
     * 활성 상태인 데이터만 필터링한다.</p>
     */
    @Override
    public List<Post> findAllActiveWithMember() {
        return queryFactory
                .selectFrom(post)
                .innerJoin(post.member, member).fetchJoin()
                .where(
                        post.delYn.eq("N"),
                        member.delYn.eq("N")
                )
                .orderBy(post.id.asc())
                .fetch();
    }

}
