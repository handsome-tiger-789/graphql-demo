package org.example.graphqldemo.post.dto;

import lombok.Builder;
import org.example.graphqldemo.post.entity.Post;

import java.time.LocalDateTime;

/**
 * REST API 응답용 게시글 DTO(Data Transfer Object).
 *
 * <p>REST API 응답에 사용되는 게시글 정보를 담는 불변 레코드 클래스.
 * 작성자 정보를 평탄화(flatten)하여 {@code memberId}와 {@code memberName}으로 포함한다.</p>
 *
 * @param id         게시글 고유 식별자
 * @param memberId   작성자 회원 ID
 * @param memberName 작성자 이름
 * @param title      게시글 제목
 * @param content    게시글 내용
 * @param viewCount  조회수
 * @param createdAt  게시글 생성일시
 */
@Builder
public record PostResponse(
        Long id,
        Long memberId,
        String memberName,
        String title,
        String content,
        int viewCount,
        LocalDateTime createdAt
) {
    /**
     * {@link Post} 엔티티를 {@link PostResponse}로 변환하는 팩토리 메서드.
     *
     * <p>게시글 엔티티와 연관된 회원 엔티티에서 작성자 정보를 추출하여
     * 평탄화된 응답 DTO를 생성한다.</p>
     *
     * @param post 변환할 게시글 엔티티
     * @return 게시글 정보가 담긴 응답 DTO (작성자 정보 평탄화)
     */
    public static PostResponse from(Post post) {
        return PostResponse.builder()
                .id(post.getId())
                .memberId(post.getMember().getId())
                .memberName(post.getMember().getName())
                .title(post.getTitle())
                .content(post.getContent())
                .viewCount(post.getViewCount())
                .createdAt(post.getCreatedAt())
                .build();
    }
}
