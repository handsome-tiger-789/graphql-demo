package org.example.modulegraphql.member.controller;

import lombok.RequiredArgsConstructor;
import org.example.modulecore.member.dto.MemberCreateRequest;
import org.example.modulecore.member.dto.MemberResponse;
import org.example.modulecore.member.dto.MemberUpdateRequest;
import org.example.modulecore.member.service.MemberService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * 회원 GraphQL 컨트롤러.
 *
 * <p>회원 목록 조회(Query)와 회원 생성(Mutation)을 제공한다.</p>
 */
@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @QueryMapping
    public List<MemberResponse> members() {
        return memberService.getMembers();
    }

    @MutationMapping
    public MemberResponse createMember(@Argument MemberCreateRequest input) {
        return memberService.createMember(input);
    }

    @MutationMapping
    public MemberResponse updateMember(@Argument Long id, @Argument MemberUpdateRequest input) {
        return memberService.updateMember(id, input);
    }

    @MutationMapping
    public Boolean deleteMember(@Argument Long id) {
        memberService.deleteMember(id);
        return true;
    }
}
