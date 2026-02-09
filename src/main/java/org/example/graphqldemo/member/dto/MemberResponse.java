package org.example.graphqldemo.member.dto;

import lombok.Builder;
import org.example.graphqldemo.member.entity.Member;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
public record MemberResponse(
        Long id,
        String name,
        String email,
        LocalDate birth,
        LocalDateTime createdAt
) {
    public static MemberResponse from(Member member) {
        return MemberResponse.builder()
                .id(member.getId())
                .name(member.getName())
                .email(member.getEmail())
                .birth(member.getBirth())
                .createdAt(member.getCreatedAt())
                .build();
    }
}
