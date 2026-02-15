package org.example.graphqldemo.member.service;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.member.dto.MemberDto;
import org.example.graphqldemo.member.dto.MemberResponse;
import org.example.graphqldemo.member.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 회원 관련 비즈니스 로직을 처리하는 서비스 클래스.
 *
 * <p>회원 데이터의 조회를 담당하며, 읽기 전용 트랜잭션으로 동작한다.
 * REST API와 GraphQL 양쪽에서 사용되는 공통 서비스이다.</p>
 *
 * @see MemberRepository
 * @see MemberResponse
 * @see MemberDto
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    /**
     * 회원 데이터 접근을 위한 레포지토리
     */
    private final MemberRepository memberRepository;

    /**
     * 활성 상태인 전체 회원 목록을 REST API 응답 형식으로 조회한다.
     *
     * <p>삭제되지 않은({@code delYn = "N"}) 모든 회원을 ID 오름차순으로 조회하여
     * {@link MemberResponse} DTO로 변환하여 반환한다.</p>
     *
     * @return REST API용 회원 응답 DTO 목록
     */
    public List<MemberResponse> findAll() {
        return memberRepository.findByDelYnOrderByIdAsc("N").stream()
                .map(MemberResponse::from)
                .toList();
    }

    /**
     * 활성 상태인 전체 회원 목록을 GraphQL 응답 형식으로 조회한다.
     *
     * <p>삭제되지 않은({@code delYn = "N"}) 모든 회원을 ID 오름차순으로 조회하여
     * {@link MemberDto}로 변환하여 반환한다.</p>
     *
     * @return GraphQL용 회원 DTO 목록
     */
    public List<MemberDto> findAllDto() {
        return memberRepository.findByDelYnOrderByIdAsc("N").stream()
                .map(MemberDto::from)
                .toList();
    }
}
