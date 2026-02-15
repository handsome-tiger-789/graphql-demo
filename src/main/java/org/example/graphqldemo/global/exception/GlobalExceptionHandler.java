package org.example.graphqldemo.global.exception;

import org.example.graphqldemo.global.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 전역 예외 처리 핸들러.
 *
 * <p>애플리케이션에서 발생하는 예외를 가로채어 일관된 형식의
 * {@link ApiResponse} 에러 응답으로 변환한다.</p>
 *
 * <ul>
 *   <li>{@link CustomException} - 비즈니스 로직에서 명시적으로 발생시킨 예외 처리</li>
 *   <li>{@link Exception} - 예상하지 못한 서버 내부 오류 처리</li>
 * </ul>
 *
 * @see CustomException
 * @see ErrorCode
 * @see ApiResponse
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * {@link CustomException}을 처리하여 에러 응답을 반환한다.
     *
     * <p>비즈니스 로직에서 발생한 커스텀 예외의 에러 코드를 기반으로
     * 적절한 HTTP 상태 코드와 메시지를 포함한 응답을 생성한다.</p>
     *
     * @param e 발생한 커스텀 예외
     * @return 에러 코드에 해당하는 HTTP 상태와 메시지를 포함한 응답
     */
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ApiResponse<Void>> handleCustomException(CustomException e) {
        ErrorCode errorCode = e.getErrorCode();
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(ApiResponse.error(errorCode));
    }

    /**
     * 예상하지 못한 {@link Exception}을 처리하여 에러 응답을 반환한다.
     *
     * <p>처리되지 않은 모든 예외를 잡아서 500 Internal Server Error 응답으로 변환한다.</p>
     *
     * @param e 발생한 예외
     * @return 500 상태 코드와 서버 내부 오류 메시지를 포함한 응답
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(Exception e) {
        ErrorCode errorCode = ErrorCode.INTERNAL_SERVER_ERROR;
        return ResponseEntity
                .status(errorCode.getHttpStatus())
                .body(ApiResponse.error(errorCode));
    }
}
