package org.example.graphqldemo.post.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.post.entity.Post;

import java.util.List;

import static org.example.graphqldemo.member.entity.QMember.member;
import static org.example.graphqldemo.post.entity.QPost.post;

@RequiredArgsConstructor
public class PostRepositoryCustomImpl implements PostRepositoryCustom {

    private final JPAQueryFactory queryFactory;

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
