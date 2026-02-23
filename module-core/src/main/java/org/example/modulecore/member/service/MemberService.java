package org.example.modulecore.member.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.modulecore.error.BusinessException;
import org.example.modulecore.error.ErrorCode;
import org.example.modulecore.member.dto.MemberCreateRequest;
import org.example.modulecore.member.dto.MemberResponse;
import org.example.modulecore.member.dto.MemberUpdateRequest;
import org.example.modulecore.member.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * 회원 관련 비즈니스 로직을 처리하는 서비스.
 */
@Service
@Validated
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    public List<MemberResponse> getMembers() {
        return memberRepository.findByDelYn("N").stream()
                .map(MemberResponse::from)
                .toList();
    }

    @Transactional
    public MemberResponse createMember(@Valid MemberCreateRequest request) {
        if (memberRepository.existsByEmail(request.email())) {
            throw new BusinessException(ErrorCode.DUPLICATE_EMAIL);
        }

        return MemberResponse.from(memberRepository.save(request.toEntity()));
    }

    @Transactional
    public MemberResponse updateMember(Long id, @Valid MemberUpdateRequest request) {
        var member = memberRepository.findByIdAndDelYn(id, "N")
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        if (memberRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new BusinessException(ErrorCode.DUPLICATE_EMAIL);
        }

        member.update(request.name(), request.email(), request.password(), request.birth());
        return MemberResponse.from(member);
    }

    @Transactional
    public void deleteMember(Long id) {
        var member = memberRepository.findByIdAndDelYn(id, "N")
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND));

        member.delete();
    }
}
