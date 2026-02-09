package org.example.graphqldemo.post.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.global.response.ApiResponse;
import org.example.graphqldemo.post.dto.PostResponse;
import org.example.graphqldemo.post.service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    @GetMapping
    public ApiResponse<List<PostResponse>> findAll() {
        return ApiResponse.success(postService.findAll());
    }
}
