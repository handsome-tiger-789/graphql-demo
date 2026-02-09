package org.example.graphqldemo.member.repository;

import org.example.graphqldemo.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
