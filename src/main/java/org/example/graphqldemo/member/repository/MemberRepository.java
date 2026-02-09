package org.example.graphqldemo.member.repository;

import org.example.graphqldemo.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByDelYnOrderByIdAsc(String delYn);
}
