package com.mydailymov.exception;

import com.mydailymov.model.DTO.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {

        var fieldError = ex.getBindingResult().getFieldError();

        if (fieldError == null) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse(ErrorCodes.REQUIRED_FIELDS, ErrorMessages.REQUIRED_FIELDS));
        }

        String field = fieldError.getField();

        String code;
        String message;

        switch (field) {
            case "username":
                code = ErrorCodes.INVALID_EMAIL;
                message = ErrorMessages.INVALID_EMAIL;
                break;

            case "password":
                code = ErrorCodes.INVALID_PASSWORD;
                message = ErrorMessages.INVALID_PASSWORD;
                break;

            default:
                code = ErrorCodes.REQUIRED_FIELDS;
                message = ErrorMessages.REQUIRED_FIELDS;
        }

        return ResponseEntity.badRequest()
                .body(new ErrorResponse(code, message));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex) {

        if ("MOVTYPE_NOT_FOUND".equals(ex.getMessage())) {
            return ResponseEntity.status(404)
                    .body(new ErrorResponse("MOVTYPE_NOT_FOUND", "MovType not found"));
        }

        if ("INVALID_MOVTYPE_DATA".equals(ex.getMessage())) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("INVALID_MOVTYPE_DATA", "Invalid movtype data"));
        }

        if ("CLASSIFICATION_NOT_FOUND".equals(ex.getMessage())) {
            return ResponseEntity.status(404)
                    .body(new ErrorResponse("CLASSIFICATION_NOT_FOUND", "Classification not found"));
        }

        if ("INVALID_CLASSIFICATION_DATA".equals(ex.getMessage())) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("INVALID_CLASSIFICATION_DATA", "Invalid classification data"));
        }
        return ResponseEntity.status(500)
                .body(new ErrorResponse("INTERNAL_ERROR", "Unexpected error"));


    }

}