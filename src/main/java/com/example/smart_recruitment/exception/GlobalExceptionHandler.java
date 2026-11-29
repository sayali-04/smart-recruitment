
package com.example.smart_recruitment.exception;

import com.example.smart_recruitment.entity.ApplicationStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import com.example.smart_recruitment.exception.ApplicationNotFoundException;
import com.example.smart_recruitment.exception.CandidateNotFoundException;
import com.example.smart_recruitment.exception.JobNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<String> handleDuplicateEmail(
            DuplicateEmailException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }
    @ExceptionHandler(DuplicateApplicationException.class)
    public ResponseEntity<String> handleDuplicateApplication(
            DuplicateApplicationException ex) {

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.CONFLICT
        );

    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleInvalidEnum(
            MethodArgumentTypeMismatchException ex) {

        if (ex.getRequiredType() == ApplicationStatus.class) {
            return new ResponseEntity<>(
                    "Invalid application status. Allowed values: APPLIED, SHORTLISTED, REJECTED, SELECTED",
                    HttpStatus.BAD_REQUEST
            );
        }

        return new ResponseEntity<>(
                "Invalid request parameter",
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(ApplicationNotFoundException.class)
    public ResponseEntity<String> handleApplicationNotFound(
            ApplicationNotFoundException ex) {

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }
    @ExceptionHandler(CandidateNotFoundException.class)
    public ResponseEntity<String> handleCandidateNotFound(
            CandidateNotFoundException ex) {

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }
    @ExceptionHandler(JobNotFoundException.class)
    public ResponseEntity<String> handleJobNotFound(
            JobNotFoundException ex) {

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        FieldError error = ex.getBindingResult().getFieldError();

        String message = (error != null)
                ? error.getDefaultMessage()
                : "Invalid input";

        return new ResponseEntity<>(
                message,
                HttpStatus.BAD_REQUEST
        );
    }
}
