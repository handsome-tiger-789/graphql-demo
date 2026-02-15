package org.example.graphqldemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * GraphQL Demo 애플리케이션의 메인 진입점 클래스.
 *
 * <p>Spring Boot 기반의 GraphQL + REST API 서버를 구동하며,
 * JPA Auditing 기능을 활성화하여 엔티티의 생성일시/수정일시를 자동으로 관리한다.</p>
 *
 * @see org.example.graphqldemo.global.entity.BaseEntity
 */
@EnableJpaAuditing
@SpringBootApplication
public class GraphqlDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(GraphqlDemoApplication.class, args);
    }

}
