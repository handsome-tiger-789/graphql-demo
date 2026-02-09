package org.example.graphqldemo.member.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.member.dto.MemberDto;
import org.example.graphqldemo.member.service.MemberService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MemberGraphqlController {

    private final MemberService memberService;

    @QueryMapping
    public List<MemberDto> members() {
        return memberService.findAllDto();
    }
}
