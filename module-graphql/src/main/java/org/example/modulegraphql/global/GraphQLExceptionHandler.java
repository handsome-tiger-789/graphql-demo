package org.example.modulegraphql.global;

import graphql.ErrorClassification;
import graphql.GraphQLError;
import graphql.schema.DataFetchingEnvironment;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.example.modulecore.error.BusinessException;
import org.example.modulecore.error.ErrorCode;
import org.springframework.graphql.data.method.annotation.GraphQlExceptionHandler;
import org.springframework.web.bind.annotation.ControllerAdvice;

/**
 * GraphQL 전역 예외 처리기.
 *
 * <p>DataFetcher에서 발생하는 예외를 공통으로 잡아
 * GraphQL 표준 에러 응답으로 변환한다.</p>
 */
@ControllerAdvice
public class GraphQLExceptionHandler {

    /** Bean Validation 검증 실패 (필드 누락, 형식 오류 등) */
    @GraphQlExceptionHandler(ConstraintViolationException.class)
    public GraphQLError handleConstraintViolation(ConstraintViolationException e, DataFetchingEnvironment env) {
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

    /** 비즈니스 로직 예외 (이메일 중복 등) */
    @GraphQlExceptionHandler(BusinessException.class)
    public GraphQLError handleBusinessException(BusinessException e, DataFetchingEnvironment env) {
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
        return GraphQLError.newError()
                .errorType(ErrorClassification.errorClassification("INTERNAL_SERVER_ERROR"))
                .message(ErrorCode.INTERNAL_SERVER_ERROR.getMessage())
                .path(env.getExecutionStepInfo().getPath())
                .location(env.getField().getSourceLocation())
                .build();
    }
}
