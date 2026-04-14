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
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionhandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleResourceNotFound(NotFoundException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("resource not found")
                .message(e.getMessage())
                .statusCode(HttpStatus.NOT_FOUND)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleBadRequest(BadRequestException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("bad request")
                .message(e.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(UnprocessableEntityException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleUnprocessableEntity(UnprocessableEntityException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("unprocessable entity")
                .message(e.getMessage())
                .statusCode(HttpStatus.UNPROCESSABLE_CONTENT)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(MissingContentException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleMissingContent(MissingContentException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("missing content")
                .message(e.getMessage())
                .statusCode(HttpStatus.NOT_ACCEPTABLE)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(UpstreamServerFailureException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleUpstreamFailure(UpstreamServerFailureException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("upstream server failure")
                .message(e.getMessage())
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(BadGateWayException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleBadGateWay(BadGateWayException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("bad gateway encountered")
                .message(e.getMessage())
               .statusCode(HttpStatus.BAD_GATEWAY)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleResourceAccessException(ResourceAccessException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("server error")
                .message(e.getMessage()+" :error while trying to contact https://api.genderize.io")
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleHandlerMethodValidationException(HandlerMethodValidationException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("bad request")
                .message(e.getMessage()+" :name must not be blank and only contain alphabet characters")
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(URISyntaxException.class)
    public ResponseEntity<@NonNull ErrorResponse> handleURISyntaxException(URISyntaxException e){
        final ErrorResponse errorResponse = ErrorResponse.builder()
                .error("bad request")
                .message(e.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
    }
}
