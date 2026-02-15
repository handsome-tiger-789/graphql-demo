package org.example.graphqldemo.member.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.global.response.ApiResponse;
import org.example.graphqldemo.member.dto.MemberResponse;
import org.example.graphqldemo.member.service.MemberService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 회원 관련 REST API 컨트롤러.
 *
 * <p>회원 정보를 조회하는 REST API 엔드포인트를 제공한다.
 * 기본 경로: {@code /api/members}</p>
 *
 * @see MemberService
 * @see MemberResponse
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {

    /** 회원 비즈니스 로직을 처리하는 서비스 */
    private final MemberService memberService;

    /**
     * 활성 상태인 전체 회원 목록을 조회한다.
     *
     * <p>삭제되지 않은 모든 회원을 ID 오름차순으로 반환한다.</p>
     *
     * @return 회원 응답 DTO 목록을 포함한 API 응답
     */
    @GetMapping
    public ApiResponse<List<MemberResponse>> findAll() {
        return ApiResponse.success(memberService.findAll());
    }
}
