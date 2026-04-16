package com.api.hng.handler;

import com.api.hng.dto.ErrorResponse;
import com.api.hng.exception.*;
import lombok.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.net.URISyntaxException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleResourceNotFound(NotFoundException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("resource not found")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleBadRequest(BadRequestException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("bad request")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleUnprocessableEntity(UnprocessableEntityException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("error")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT).body(errorResponse);
    }

    @ExceptionHandler(MissingContentException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleMissingContent(MissingContentException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("missing content")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(errorResponse);
    }

    @ExceptionHandler(UpstreamServerFailureException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleUpstreamFailure(UpstreamServerFailureException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("error")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(BadGateWayException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleBadGateWay(BadGateWayException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("error")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(errorResponse);
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleResourceAccessException(ResourceAccessException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("error")
                .message(e.getMessage()+" :error while trying to contact https://api.genderize.io")
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleHandlerMethodValidationException(HandlerMethodValidationException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("error")
                .message("name is not a string")
                .build();
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(errorResponse);
    }

    @ExceptionHandler(URISyntaxException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleURISyntaxException(URISyntaxException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .status("error")
                .message(e.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
}
