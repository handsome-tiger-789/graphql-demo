package org.example.graphqldemo.post.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.post.dto.PostDto;
import org.example.graphqldemo.post.service.PostService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * 게시글 관련 GraphQL 컨트롤러.
 *
 * <p>GraphQL 스키마에 정의된 게시글 관련 Query를 처리한다.
 * {@code @QueryMapping}을 통해 GraphQL 쿼리와 메서드를 매핑한다.</p>
 *
 * @see PostService
 * @see PostDto
 */
@Controller
@RequiredArgsConstructor
public class PostGraphqlController {

    /** 게시글 비즈니스 로직을 처리하는 서비스 */
    private final PostService postService;

    /**
     * 활성 상태인 전체 게시글 목록을 조회하는 GraphQL Query.
     *
     * <p>GraphQL 스키마의 {@code posts} 쿼리에 매핑되며,
     * 삭제되지 않은 게시글과 작성자 정보를 함께 반환한다.</p>
     *
     * @return 게시글 DTO 목록 (작성자 정보 포함)
     */
    @QueryMapping
    public List<PostDto> posts() {
        return postService.findAllDto();
    }
}
