package library_managment.exception;
import jakarta.validation.Valid;
import library_managment.dto.requestDTO.CategoryRequestDTO;
import library_managment.dto.responseDTO.CategoryResponseDTO;
import library_managment.exception.alreadyException.AlreadyIssuedException;
import library_managment.exception.alreadyException.AlreadyReturnedException;
import library_managment.exception.dublicateException.DuplicateEmailException;
import library_managment.exception.dublicateException.DuplicateIsbnException;
import library_managment.exception.notFoundException.BookNotAvailableException;
import library_managment.exception.notFoundException.BookNotFoundException;
import library_managment.exception.notFoundException.IssueNotFoundException;
import library_managment.exception.notFoundException.UserNotFoundException;
import library_managment.exception.notFoundException.CategoryNotFoundException;
import library_managment.exception.dublicateException.DuplicateCategoryException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice(basePackages = "library_managment.controller.rest")
public class RestExceptionHandler {

    @ExceptionHandler({CategoryNotFoundException.class, UserNotFoundException.class,
            BookNotFoundException.class, IssueNotFoundException.class})
    public ResponseEntity<Map<String, String>> handleNotFound(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler({DuplicateCategoryException.class, DuplicateEmailException.class, DuplicateIsbnException.class})
    public ResponseEntity<Map<String, String>> handleDuplicate(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler({BookNotAvailableException.class, AlreadyIssuedException.class, AlreadyReturnedException.class})
    public ResponseEntity<Map<String, String>> handleBadRequest(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Validation failed"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Something went wrong: " + ex.getMessage()));
    }
    }
