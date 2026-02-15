package org.example.graphqldemo.global.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 모든 엔티티의 공통 필드를 정의하는 추상 기반 엔티티 클래스.
 *
 * <p>소프트 삭제(논리 삭제) 여부, 생성일시, 수정일시를 공통으로 관리한다.
 * JPA Auditing을 통해 생성일시와 수정일시가 자동으로 설정된다.</p>
 *
 * @see org.springframework.data.jpa.domain.support.AuditingEntityListener
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    /** 삭제 여부 ("N": 미삭제, "Y": 삭제) */
    @Column(nullable = false, length = 1)
    private String delYn = "N";

    /** 생성일시 (최초 저장 시 자동 설정, 이후 변경 불가) */
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /** 수정일시 (엔티티 변경 시 자동 갱신) */
    @LastModifiedDate
    private LocalDateTime updatedAt;

    /**
     * 엔티티를 논리적으로 삭제한다.
     *
     * <p>실제 데이터베이스에서 레코드를 제거하지 않고,
     * 삭제 여부 플래그({@code delYn})를 "Y"로 변경하여 소프트 삭제를 수행한다.</p>
     */
    public void delete() {
        this.delYn = "Y";
    }
}
