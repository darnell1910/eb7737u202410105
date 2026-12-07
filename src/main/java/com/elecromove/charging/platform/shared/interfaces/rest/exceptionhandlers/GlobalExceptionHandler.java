package com.elecromove.charging.platform.shared.interfaces.rest.exceptionhandlers;

import com.elecromove.charging.platform.shared.domain.exceptions.BusinessRuleViolationException;
import com.elecromove.charging.platform.shared.domain.exceptions.DomainException;
import com.elecromove.charging.platform.shared.domain.exceptions.InvalidValueException;
import com.elecromove.charging.platform.shared.domain.exceptions.ResourceConflictException;
import com.elecromove.charging.platform.shared.domain.exceptions.ResourceNotFoundException;
import com.elecromove.charging.platform.shared.interfaces.rest.resources.ErrorResource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;


@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(InvalidValueException.class)
    public ResponseEntity<ErrorResource> handleInvalidValue(InvalidValueException exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResource> handleMessageNotReadable(HttpMessageNotReadableException exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, "request.body.invalid");
    }


    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResource> handleArgumentTypeMismatch(MethodArgumentTypeMismatchException exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, "request.parameter.invalid");
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResource> handleResourceNotFound(ResourceNotFoundException exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception);
    }

    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ErrorResource> handleResourceConflict(ResourceConflictException exception) {
        return buildResponse(HttpStatus.CONFLICT, exception);
    }

    @ExceptionHandler(ConcurrencyFailureException.class)
    public ResponseEntity<ErrorResource> handleConcurrencyFailure(ConcurrencyFailureException exception) {
        return buildResponse(HttpStatus.CONFLICT, "charging-station.concurrency-conflict");
    }


    @ExceptionHandler(BusinessRuleViolationException.class)
    public ResponseEntity<ErrorResource> handleBusinessRuleViolation(BusinessRuleViolationException exception) {
        return buildResponse(HttpStatus.UNPROCESSABLE_CONTENT, exception);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResource> handleException(Exception exception) {
        if (exception instanceof ErrorResponse errorResponse) {
            var status = errorResponse.getStatusCode();
            return buildResponse(status, messageKeyFor(status));
        }
        log.error("Unexpected error", exception);
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "error.internal");
    }


    private String messageKeyFor(HttpStatusCode status) {
        return switch (status.value()) {
            case 404 -> "error.not-found";
            case 405 -> "error.method-not-allowed";
            case 415 -> "error.unsupported-media-type";
            default -> status.is5xxServerError() ? "error.internal" : "error.request";
        };
    }


    private ResponseEntity<ErrorResource> buildResponse(HttpStatusCode status, DomainException exception) {
        return buildResponse(status, exception.getMessageKey(), exception.getMessageArguments());
    }


    private ResponseEntity<ErrorResource> buildResponse(HttpStatusCode status, String messageKey,
                                                        Object... messageArguments) {
        var message = messageSource.getMessage(messageKey, messageArguments, messageKey,
                LocaleContextHolder.getLocale());
        return ResponseEntity.status(status).body(new ErrorResource(status.value(), message));
    }
}