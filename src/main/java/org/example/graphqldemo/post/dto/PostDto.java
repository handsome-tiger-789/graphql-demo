package org.example.graphqldemo.post.dto;

import lombok.Builder;
import org.example.graphqldemo.member.dto.MemberDto;
import org.example.graphqldemo.post.entity.Post;

import java.time.LocalDateTime;

@Builder
public record PostDto(
        Long id,
        String title,
        String content,
        int viewCount,
        LocalDateTime createdAt,
        MemberDto member
) {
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
