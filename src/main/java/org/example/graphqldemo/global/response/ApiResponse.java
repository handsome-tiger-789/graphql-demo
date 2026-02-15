package org.example.graphqldemo.global.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import org.example.graphqldemo.global.exception.ErrorCode;

/**
 * REST API의 공통 응답 래퍼 클래스.
 *
 * <p>모든 REST API 응답을 일관된 형식으로 감싸며,
 * 상태 코드, 메시지, 데이터를 포함한다.
 * {@code data} 필드가 {@code null}인 경우 JSON 직렬화 시 생략된다.</p>
 *
 * <p>사용 예시:</p>
 * <ul>
 *   <li>성공 응답: {@code ApiResponse.success(data)}</li>
 *   <li>에러 응답: {@code ApiResponse.error(errorCode)}</li>
 * </ul>
 *
 * @param <T> 응답 데이터의 타입
 */
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    /** HTTP 상태 코드 */
    private final int status;

    /** 응답 메시지 (성공 시 "SUCCESS", 실패 시 에러 메시지) */
    private final String message;

    /** 응답 데이터 (에러 응답 시 null) */
    private final T data;

    /**
     * ApiResponse 인스턴스를 생성한다.
     *
     * @param status  HTTP 상태 코드
     * @param message 응답 메시지
     * @param data    응답 데이터
     */
    @Builder
    private ApiResponse(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    /**
     * 성공 응답을 생성한다.
     *
     * <p>HTTP 상태 코드 200과 "SUCCESS" 메시지, 그리고 전달된 데이터를 포함한다.</p>
     *
     * @param data 응답에 포함할 데이터
     * @param <T>  응답 데이터의 타입
     * @return 성공 응답 객체
     */
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .status(200)
                .message("SUCCESS")
                .data(data)
                .build();
    }

    /**
     * 에러 응답을 생성한다.
     *
     * <p>{@link ErrorCode}에 정의된 HTTP 상태 코드와 에러 메시지를 포함하며,
     * 데이터 필드는 포함하지 않는다.</p>
     *
     * @param errorCode 에러 코드
     * @return 에러 응답 객체
     */
    public static ApiResponse<Void> error(ErrorCode errorCode) {
        return ApiResponse.<Void>builder()
                .status(errorCode.getHttpStatus().value())
                .message(errorCode.getMessage())
                .build();
    }
}
