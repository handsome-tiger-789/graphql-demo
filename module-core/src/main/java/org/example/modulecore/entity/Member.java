package org.example.modulecore.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 회원 정보를 나타내는 JPA 엔티티.
 *
 * <p>회원의 기본 정보(이름, 이메일, 비밀번호, 생년월일)를 관리하며,
 * 게시글({@link Post})과 일대다(1:N) 관계를 맺고 있다.
 * {@link BaseEntity}를 상속하여 삭제 여부, 생성/수정일시를 공통으로 관리한다.</p>
 *
 * @see BaseEntity
 * @see Post
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member extends BaseEntity {

    /** 회원 고유 식별자 (자동 생성) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 회원 이름 (최대 20자) */
    @Column(nullable = false, length = 20)
    private String name;

    /** 회원 이메일 (고유값) */
    @Column(nullable = false, unique = true)
    private String email;

    /** 회원 비밀번호 */
    @Column(nullable = false)
    private String password;

    /** 회원 생년월일 */
    @Column(nullable = false)
    private LocalDate birth;

    /** 회원이 작성한 게시글 목록 (지연 로딩) */
    @OneToMany(mappedBy = "member")
    private List<Post> posts = new ArrayList<>();

    /**
     * 회원 엔티티를 생성한다.
     *
     * @param name     회원 이름
     * @param email    회원 이메일
     * @param password 회원 비밀번호
     * @param birth    회원 생년월일
     */
    @Builder
    public Member(String name, String email, String password, LocalDate birth) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.birth = birth;
    }

    public void update(String name, String email, String password, LocalDate birth) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.birth = birth;
    }
}
