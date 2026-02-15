package org.example.graphqldemo.global.exception;

import lombok.Getter;

/**
 * 애플리케이션 전역에서 사용되는 커스텀 예외 클래스.
 *
 * <p>{@link ErrorCode}를 기반으로 HTTP 상태 코드와 에러 메시지를 함께 전달한다.
 * 비즈니스 로직에서 예외 상황 발생 시 이 예외를 던지면,
 * {@link GlobalExceptionHandler}에서 일관된 형식으로 에러 응답을 반환한다.</p>
 *
 * @see ErrorCode
 * @see GlobalExceptionHandler
 */
@Getter
public class CustomException extends RuntimeException {

    /** 예외에 대응하는 에러 코드 */
    private final ErrorCode errorCode;

    /**
     * 지정된 에러 코드로 커스텀 예외를 생성한다.
     *
     * @param errorCode 예외에 대응하는 에러 코드
     */
    public CustomException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
