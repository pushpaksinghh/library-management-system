package library_managment.exception;

import library_managment.exception.alreadyException.AlreadyIssuedException;
import library_managment.exception.alreadyException.AlreadyReturnedException;
import library_managment.exception.dublicateException.DuplicateCategoryException;
import library_managment.exception.dublicateException.DuplicateEmailException;
import library_managment.exception.dublicateException.DuplicateIsbnException;
import library_managment.exception.notFoundException.*;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandle {
    // ==================== 404 NOT FOUND ====================

    @ExceptionHandler(CategoryNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCategoryNotFound(CategoryNotFoundException ex , Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error/404";
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public  String handleUserNotFound(UserNotFoundException ex,Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error/404";
    }
    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleBookNotFound(BookNotFoundException ex,Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error/404";

    }
    @ExceptionHandler(IssueNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String issueNotFound(IssueNotFoundException ex,Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error/404";
    }

// ==================== 409 CONFLICT ====================
@ExceptionHandler(DuplicateCategoryException.class)
@ResponseStatus(HttpStatus.CONFLICT)
   public String handleDuplicateCategory(DuplicateCategoryException ex, Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error/409";
}
@ExceptionHandler(DuplicateEmailException.class)
@ResponseStatus(HttpStatus.CONFLICT)
public String handleDuplicateEmail(DuplicateEmailException ex ,Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error/409";
}
    @ExceptionHandler(DuplicateIsbnException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleDuplicateIsbn(DuplicateIsbnException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/409";
    }

    // ==================== 400 BAD REQUEST ====================


    @ExceptionHandler(BookNotAvailableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBookNotAvailable(BookNotAvailableException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/400";
    }

    @ExceptionHandler(AlreadyIssuedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleAlreadyIssued(AlreadyIssuedException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/400";
    }

    @ExceptionHandler(AlreadyReturnedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleAlreadyReturned(AlreadyReturnedException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error/400";
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleValidationErrors(MethodArgumentNotValidException ex, Model model) {
        model.addAttribute("errorMessage", "Validation failed. Please check your input.");
        return "error/400";
    }

    // ==================== 500 INTERNAL SERVER ERROR ====================

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleGenericException(Exception ex, Model model) {
        model.addAttribute("errorMessage", "Something went wrong: " + ex.getMessage());
        return "error/500";
    }
}
