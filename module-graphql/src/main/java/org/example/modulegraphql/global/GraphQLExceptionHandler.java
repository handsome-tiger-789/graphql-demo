package org.example.modulegraphql.global;

import graphql.ErrorClassification;
import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.example.modulecore.error.BusinessException;
import org.example.modulecore.error.ErrorCode;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;

import java.time.format.DateTimeParseException;

/**
 * GraphQL 전역 예외 처리기.
 *
 * <p>DataFetcher에서 발생하는 예외를 공통으로 잡아
 * GraphQL 표준 에러 응답으로 변환한다.</p>
 */
@Slf4j
@ControllerAdvice
public class GraphQLExceptionHandler {

    /** Bean Validation 검증 실패 (필드 누락, 형식 오류 등) */
    @GraphQlExceptionHandler(ConstraintViolationException.class)
    public GraphQLError handleConstraintViolation(ConstraintViolationException e, DataFetchingEnvironment env) {
        log.warn("[Validation] ConstraintViolation: {}", e.getMessage());
        String message = e.getConstraintViolations().stream()
                .findFirst()
                .map(ConstraintViolation::getMessage)
                .orElse(ErrorCode.INVALID_INPUT.getMessage());

        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification("INVALID_INPUT"))
                .message(message)
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }

    /** Argument 바인딩 실패 (타입 변환 오류 — birth에 잘못된 값 등) */
    @GraphQlExceptionHandler(BindException.class)
    public GraphQLError handleBindException(BindException e, DataFetchingEnvironment env) {
        log.warn("[Binding] BindException: {}", e.getMessage());
        String message = e.getFieldErrors().stream()
                .findFirst()
                .map(this::toBindingErrorMessage)
                .orElse(ErrorCode.INVALID_INPUT.getMessage());

        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification("INVALID_INPUT"))
                .message(message)
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }

    private String toBindingErrorMessage(FieldError fieldError) {
        String field = fieldError.getField();
        if (field.contains("birth")) {
            return "날짜 형식이 올바르지 않습니다 (예: 1990-01-15)";
        }
        return "'" + field + "' 값의 형식이 올바르지 않습니다";
    }

    /** 날짜 형식 파싱 실패 (birth에 잘못된 값 등) */
    @GraphQlExceptionHandler(DateTimeParseException.class)
    public GraphQLError handleDateTimeParse(DateTimeParseException e, DataFetchingEnvironment env) {
        log.warn("[Parse] DateTimeParseException: {}", e.getMessage());
        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification("INVALID_INPUT"))
                .message("날짜 형식이 올바르지 않습니다 (예: 1990-01-15)")
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }

    /** Argument 바인딩 실패 (타입 변환 오류 등) */
    @GraphQlExceptionHandler(IllegalArgumentException.class)
    public GraphQLError handleIllegalArgument(IllegalArgumentException e, DataFetchingEnvironment env) {
        log.warn("[Parse] IllegalArgumentException: {}", e.getMessage());
        String message = "잘못된 입력값입니다";
        Throwable cause = e.getCause();
        while (cause != null) {
            if (cause instanceof DateTimeParseException) {
                message = "날짜 형식이 올바르지 않습니다 (예: 1990-01-15)";
                break;
            }
            cause = cause.getCause();
        }
        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification("INVALID_INPUT"))
                .message(message)
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }

    /** 비즈니스 로직 예외 (이메일 중복 등) */
    @GraphQlExceptionHandler(BusinessException.class)
    public GraphQLError handleBusinessException(BusinessException e, DataFetchingEnvironment env) {
        log.warn("[Business] {}: {}", e.getErrorCode().getCode(), e.getErrorCode().getMessage());
        ErrorCode errorCode = e.getErrorCode();

        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification(errorCode.getCode()))
                .message(errorCode.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }

    /** 그 외 예상하지 못한 예외 */
    @GraphQlExceptionHandler(Exception.class)
    public GraphQLError handleException(Exception e, DataFetchingEnvironment env) {
        log.error("[Unhandled] Exception: ", e);
        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification("INTERNAL_SERVER_ERROR"))
                .message(ErrorCode.INTERNAL_SERVER_ERROR.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }
}
