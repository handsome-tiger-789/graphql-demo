package org.example.graphqldemo.post.service;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.post.dto.PostDto;
import org.example.graphqldemo.post.dto.PostResponse;
import org.example.graphqldemo.post.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;

    public List<PostResponse> findAll() {
        return postRepository.findAllActiveWithMember().stream()
                .map(PostResponse::from)
                .toList();
    }

    public List<PostDto> findAllDto() {
        return postRepository.findAllActiveWithMember().stream()
                .map(PostDto::from)
                .toList();
    }
}
