package org.example.graphqldemo.post.repository;

import org.example.graphqldemo.post.entity.Post;

import java.util.List;

public interface PostRepositoryCustom {

    List<Post> findAllActiveWithMember();
}
