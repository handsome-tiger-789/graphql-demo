package org.example.graphqldemo.post.controller;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.post.dto.PostDto;
import org.example.graphqldemo.post.service.PostService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PostGraphqlController {

    private final PostService postService;

    @QueryMapping
    public List<PostDto> posts() {
        return postService.findAllDto();
    }
}
