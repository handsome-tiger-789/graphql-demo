package org.example.graphqldemo.post.service;

import lombok.RequiredArgsConstructor;
import org.example.graphqldemo.post.dto.PostDto;
import org.example.graphqldemo.post.dto.PostResponse;
import org.example.graphqldemo.post.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 게시글 관련 비즈니스 로직을 처리하는 서비스 클래스.
 *
 * <p>게시글 데이터의 조회를 담당하며, 읽기 전용 트랜잭션으로 동작한다.
 * REST API와 GraphQL 양쪽에서 사용되는 공통 서비스이다.</p>
 *
 * @see PostRepository
 * @see PostResponse
 * @see PostDto
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    /** 게시글 데이터 접근을 위한 레포지토리 */
    private final PostRepository postRepository;

    /**
     * 활성 상태인 전체 게시글 목록을 REST API 응답 형식으로 조회한다.
     *
     * <p>삭제되지 않은 게시글과 작성자 정보를 fetch join으로 함께 조회하여
     * {@link PostResponse} DTO로 변환한다.
     * 작성자 정보는 평탄화(flatten)되어 {@code memberId}, {@code memberName}으로 포함된다.</p>
     *
     * @return REST API용 게시글 응답 DTO 목록
     */
    public List<PostResponse> findAll() {
        return postRepository.findAllActiveWithMember().stream()
                .map(PostResponse::from)
                .toList();
    }

    /**
     * 활성 상태인 전체 게시글 목록을 GraphQL 응답 형식으로 조회한다.
     *
     * <p>삭제되지 않은 게시글과 작성자 정보를 fetch join으로 함께 조회하여
     * {@link PostDto}로 변환한다.
     * 작성자 정보는 중첩된 {@link org.example.graphqldemo.member.dto.MemberDto}로 포함된다.</p>
     *
     * @return GraphQL용 게시글 DTO 목록
     */
    public List<PostDto> findAllDto() {
        return postRepository.findAllActiveWithMember().stream()
                .map(PostDto::from)
                .toList();
    }
}
