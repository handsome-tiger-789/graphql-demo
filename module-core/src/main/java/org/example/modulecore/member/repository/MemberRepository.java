package org.example.modulecore.member.repository;

import org.example.modulecore.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    List<Member> findByDelYn(String delYn);

    Optional<Member> findByIdAndDelYn(Long id, String delYn);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);
}
