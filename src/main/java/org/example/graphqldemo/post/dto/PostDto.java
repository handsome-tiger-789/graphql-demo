package org.example.graphqldemo.post.dto;

import lombok.Builder;
import org.example.graphqldemo.member.dto.MemberDto;
import org.example.graphqldemo.post.entity.Post;

import java.time.LocalDateTime;

/**
 * GraphQL 응답용 게시글 DTO(Data Transfer Object).
 *
 * <p>GraphQL 쿼리 응답에 사용되는 게시글 정보를 담는 불변 레코드 클래스.
 * 작성자 정보를 {@link MemberDto}로 중첩하여 포함한다.</p>
 *
 * @param id        게시글 고유 식별자
 * @param title     게시글 제목
 * @param content   게시글 내용
 * @param viewCount 조회수
 * @param createdAt 게시글 생성일시
 * @param member    작성자 정보 DTO
 */
@Builder
public record PostDto(
        Long id,
        String title,
        String content,
        int viewCount,
        LocalDateTime createdAt,
        MemberDto member
) {
    /**
     * {@link Post} 엔티티를 {@link PostDto}로 변환하는 팩토리 메서드.
     *
     * <p>게시글 엔티티와 연관된 회원 엔티티를 함께 변환하여
     * 중첩된 DTO 구조를 생성한다.</p>
     *
     * @param post 변환할 게시글 엔티티
     * @return 게시글 정보가 담긴 DTO (작성자 정보 포함)
     */
    public static PostDto from(Post post) {
        return PostDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .viewCount(post.getViewCount())
                .createdAt(post.getCreatedAt())
                .member(MemberDto.from(post.getMember()))
                .build();
    }
}
