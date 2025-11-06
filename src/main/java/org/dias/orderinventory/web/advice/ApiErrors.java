package org.dias.orderinventory.web.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;
import java.util.*;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail onMethodArgNotValid(MethodArgumentNotValidException e) {
        var pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        pd.setTitle("Validation failed");
        var errors = new ArrayList<Map<String,Object>>();

        e.getBindingResult().getFieldErrors().forEach(fe -> errors.add(Map.of(
                "type","field", "field", fe.getField(), "msg", fe.getDefaultMessage()
        )));
        e.getBindingResult().getGlobalErrors().forEach(ge -> errors.add(Map.of(
                "type","object", "object", ge.getObjectName(), "msg", ge.getDefaultMessage()
        )));
        pd.setProperty("errors", errors);
        return pd;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    ProblemDetail onConstraintViolation(ConstraintViolationException e) {
        var pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        pd.setTitle("Validation failed");
        pd.setProperty("errors", e.getConstraintViolations().stream().map(v -> Map.of(
                "type","param", "param", v.getPropertyPath().toString(), "msg", v.getMessage()
        )).toList());
        return pd;
    }
}