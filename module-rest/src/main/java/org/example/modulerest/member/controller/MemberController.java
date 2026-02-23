package org.example.modulerest.member.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.modulecore.member.dto.MemberCreateRequest;
import org.example.modulecore.member.dto.MemberResponse;
import org.example.modulecore.member.dto.MemberUpdateRequest;
import org.example.modulecore.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 회원 API 컨트롤러.
 *
 * <p>회원 목록 조회(GET)와 회원 생성(POST)을 제공한다.</p>
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    public List<MemberResponse> getMembers() {
        return memberService.getMembers();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse createMember(@Valid @RequestBody MemberCreateRequest request) {
        return memberService.createMember(request);
    }

    @PutMapping("/{id}")
    public MemberResponse updateMember(@PathVariable Long id, @Valid @RequestBody MemberUpdateRequest request) {
        return memberService.updateMember(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
    }
}
