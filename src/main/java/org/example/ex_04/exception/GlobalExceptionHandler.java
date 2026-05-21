package org.example.ex_04.exception;

import org.example.ex_04.dto.ErrorResponse;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            ResourceNotFoundException.class
    )
    public ResponseEntity<ErrorResponse>
    handleResourceNotFound(
            ResourceNotFoundException ex
    ){

        ErrorResponse error =
                new ErrorResponse(
                        404,
                        "Không tìm thấy"
                );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);

    }

}