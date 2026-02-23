package org.example.modulecore.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.modulecore.entity.Member;

import java.time.LocalDate;

/**
 * 회원 생성 요청 DTO.
 *
 * <p>REST, GraphQL 공통으로 사용되며,
 * Bean Validation으로 입력값을 검증한다.</p>
 */
public record MemberCreateRequest(
        @NotBlank(message = "이름은 필수입니다")
        @Size(max = 20, message = "이름은 20자 이하여야 합니다")
        String name,

        @NotBlank(message = "이메일은 필수입니다")
        @Email(message = "올바른 이메일 형식이 아닙니다")
        String email,

        @NotBlank(message = "비밀번호는 필수입니다")
        String password,

        @NotNull(message = "생년월일은 필수입니다")
        LocalDate birth
) {

    public Member toEntity() {
        return Member.builder()
                .name(name)
                .email(email)
                .password(password)
                .birth(birth)
                .build();
    }
}
