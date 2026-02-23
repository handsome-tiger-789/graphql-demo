package org.example.modulecore.entity;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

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
