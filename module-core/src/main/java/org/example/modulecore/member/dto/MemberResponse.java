package org.example.modulecore.member.dto;

import org.example.modulecore.entity.Member;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 회원 응답 DTO.
 *
 * <p>비밀번호, 삭제 여부 등 민감 정보를 제외하고
 * 클라이언트에 반환할 회원 정보만 담는다.</p>
 */
public record MemberResponse(
        Long id,
        String name,
        String email,
        LocalDate birth,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static MemberResponse from(Member member) {
        return new MemberResponse(
                member.getId(),
                member.getName(),
                member.getEmail(),
                member.getBirth(),
                member.getCreatedAt(),
                member.getUpdatedAt()
        );
    }
}
