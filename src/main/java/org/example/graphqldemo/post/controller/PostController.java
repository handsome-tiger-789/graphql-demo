package org.example.graphqldemo.post.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.global.response.ApiResponse;
import org.example.graphqldemo.post.dto.PostResponse;
import org.example.graphqldemo.post.service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 게시글 관련 REST API 컨트롤러.
 *
 * <p>게시글 정보를 조회하는 REST API 엔드포인트를 제공한다.
 * 기본 경로: {@code /api/posts}</p>
 *
 * @see PostService
 * @see PostResponse
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {

    /** 게시글 비즈니스 로직을 처리하는 서비스 */
    private final PostService postService;

    /**
     * 활성 상태인 전체 게시글 목록을 조회한다.
     *
     * <p>삭제되지 않은 게시글과 그 작성자 정보를 함께 반환한다.
     * 작성자 정보는 fetch join으로 N+1 문제 없이 조회된다.</p>
     *
     * @return 게시글 응답 DTO 목록을 포함한 API 응답
     */
    @GetMapping
    public ApiResponse<List<PostResponse>> findAll() {
        return ApiResponse.success(postService.findAll());
    }
}
