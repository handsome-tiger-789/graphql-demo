package org.example.graphqldemo.member.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.member.dto.MemberDto;
import org.example.graphqldemo.member.service.MemberService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * 회원 관련 GraphQL 컨트롤러.
 *
 * <p>GraphQL 스키마에 정의된 회원 관련 Query를 처리한다.
 * {@code @QueryMapping}을 통해 GraphQL 쿼리와 메서드를 매핑한다.</p>
 *
 * @see MemberService
 * @see MemberDto
 */
@Controller
@RequiredArgsConstructor
public class MemberGraphqlController {

    /** 회원 비즈니스 로직을 처리하는 서비스 */
    private final MemberService memberService;

    /**
     * 활성 상태인 전체 회원 목록을 조회하는 GraphQL Query.
     *
     * <p>GraphQL 스키마의 {@code members} 쿼리에 매핑되며,
     * 삭제되지 않은 모든 회원을 반환한다.</p>
     *
     * @return 회원 DTO 목록
     */
    @QueryMapping
    public List<MemberDto> members() {
        return memberService.findAllDto();
    }
}
