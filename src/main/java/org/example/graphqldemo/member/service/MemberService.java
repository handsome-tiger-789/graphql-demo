package org.example.graphqldemo.member.service;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.member.dto.MemberDto;
import org.example.graphqldemo.member.dto.MemberResponse;
import org.example.graphqldemo.member.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    public List<MemberResponse> findAll() {
        return memberRepository.findByDelYnOrderByIdAsc("N").stream()
                .map(MemberResponse::from)
                .toList();
    }

    public List<MemberDto> findAllDto() {
        return memberRepository.findByDelYnOrderByIdAsc("N").stream()
                .map(MemberDto::from)
                .toList();
    }
}
