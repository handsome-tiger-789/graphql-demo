package org.example.graphqldemo.post.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.graphqldemo.global.entity.BaseEntity;
import org.example.graphqldemo.member.entity.Member;

/**
 * 게시글 정보를 나타내는 JPA 엔티티.
 *
 * <p>게시글의 제목, 내용, 조회수를 관리하며,
 * 작성자({@link Member})와 다대일(N:1) 관계를 맺고 있다.
 * {@link BaseEntity}를 상속하여 삭제 여부, 생성/수정일시를 공통으로 관리한다.</p>
 *
 * @see BaseEntity
 * @see Member
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Post extends BaseEntity {

    /** 게시글 고유 식별자 (자동 생성) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 게시글 작성자 (지연 로딩, 외래키: member_id) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    /** 게시글 제목 (최대 100자) */
    @Column(nullable = false, length = 100)
    private String title;

    /** 게시글 내용 (TEXT 타입) */
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    /** 조회수 (기본값: 0) */
    @Column(nullable = false)
    private int viewCount = 0;

    /**
     * 게시글 엔티티를 생성한다.
     *
     * @param member  게시글 작성자
     * @param title   게시글 제목
     * @param content 게시글 내용
     */
    @Builder
    public Post(Member member, String title, String content) {
        this.member = member;
        this.title = title;
        this.content = content;
    }
}
