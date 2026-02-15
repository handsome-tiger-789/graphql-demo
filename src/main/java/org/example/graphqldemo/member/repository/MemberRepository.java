package org.example.graphqldemo.member.repository;

import org.example.graphqldemo.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 회원 엔티티에 대한 데이터 접근 레포지토리 인터페이스.
 *
 * <p>Spring Data JPA의 {@link JpaRepository}를 상속하여
 * 기본적인 CRUD 연산과 커스텀 쿼리 메서드를 제공한다.</p>
 *
 * @see Member
 */
public interface MemberRepository extends JpaRepository<Member, Long> {

    /**
     * 삭제 여부에 따라 회원 목록을 ID 오름차순으로 조회한다.
     *
     * @param delYn 삭제 여부 ("N": 미삭제, "Y": 삭제)
     * @return 조건에 해당하는 회원 목록
     */
    List<Member> findByDelYnOrderByIdAsc(String delYn);
}
