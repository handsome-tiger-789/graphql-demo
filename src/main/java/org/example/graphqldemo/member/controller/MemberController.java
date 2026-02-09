package org.example.graphqldemo.member.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.global.response.ApiResponse;
import org.example.graphqldemo.member.dto.MemberResponse;
import org.example.graphqldemo.member.service.MemberService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    public ApiResponse<List<MemberResponse>> findAll() {
        return ApiResponse.success(memberService.findAll());
    }
}
