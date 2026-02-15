package org.example.graphqldemo.global.config;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Querydsl 관련 빈 설정 클래스.
 *
 * <p>{@link JPAQueryFactory}를 스프링 빈으로 등록하여
 * Querydsl 기반의 타입 세이프 쿼리를 작성할 수 있도록 한다.</p>
 */
@Configuration
public class QuerydslConfig {

    /**
     * {@link JPAQueryFactory} 빈을 생성한다.
     *
     * <p>EntityManager를 주입받아 Querydsl 쿼리 팩토리를 구성하며,
     * 커스텀 레포지토리에서 동적 쿼리 작성 시 사용된다.</p>
     *
     * @param entityManager JPA 엔티티 매니저
     * @return Querydsl 쿼리 팩토리 인스턴스
     */
    @Bean
    public JPAQueryFactory jpaQueryFactory(EntityManager entityManager) {
        return new JPAQueryFactory(entityManager);
    }
}
