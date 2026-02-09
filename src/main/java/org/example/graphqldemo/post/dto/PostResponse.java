package org.example.graphqldemo.post.dto;

import lombok.Builder;
import org.example.graphqldemo.post.entity.Post;

import java.time.LocalDateTime;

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
