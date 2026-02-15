package org.example.graphqldemo.member.dto;

import lombok.Builder;
import org.example.graphqldemo.member.entity.Member;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * REST API 응답용 회원 DTO(Data Transfer Object).
 *
 * <p>REST API 응답에 사용되는 회원 정보를 담는 불변 레코드 클래스.
 * {@link Member} 엔티티에서 클라이언트에 노출할 필드만 추출하여 전달한다.</p>
 *
 * @param id        회원 고유 식별자
 * @param name      회원 이름
 * @param email     회원 이메일
 * @param birth     회원 생년월일
 * @param createdAt 회원 생성일시
 */
@Builder
public record MemberResponse(
        Long id,
        String name,
        String email,
        LocalDate birth,
        LocalDateTime createdAt
) {
    /**
     * {@link Member} 엔티티를 {@link MemberResponse}로 변환하는 팩토리 메서드.
     *
     * @param member 변환할 회원 엔티티
     * @return 회원 정보가 담긴 응답 DTO
     */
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
