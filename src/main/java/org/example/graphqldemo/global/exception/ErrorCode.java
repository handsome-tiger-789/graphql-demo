package org.example.graphqldemo.global.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * 애플리케이션에서 발생할 수 있는 에러 코드를 정의하는 열거형.
 *
 * <p>각 에러 코드는 HTTP 상태 코드와 사용자에게 표시할 메시지를 포함한다.
 * 도메인별로 에러 코드를 그룹화하여 관리한다.</p>
 *
 * @see CustomException
 * @see GlobalExceptionHandler
 */
@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // === 공통 에러 코드 ===

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 내부 오류가 발생했습니다."),
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "잘못된 입력값입니다."),

    // === 회원(Member) 관련 에러 코드 ===
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."),

    // === 게시글(Post) 관련 에러 코드 ===
    POST_NOT_FOUND(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다.");

    /** HTTP 상태 코드 */
    private final HttpStatus httpStatus;

    /** 사용자에게 표시할 에러 메시지 */
    private final String message;
}
