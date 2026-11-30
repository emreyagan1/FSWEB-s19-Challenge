package com.workintech.twitter.exception;
import org.springframework.dao.DataIntegrityViolationException;import org.springframework.http.*;import org.springframework.validation.FieldError;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;import java.time.LocalDateTime;import java.util.*;
@RestControllerAdvice public class GlobalExceptionHandler{
 @ExceptionHandler(ResourceNotFoundException.class) public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException e){return response(HttpStatus.NOT_FOUND,e.getMessage());}
 @ExceptionHandler(BadRequestException.class) public ResponseEntity<Map<String,Object>> bad(BadRequestException e){return response(HttpStatus.BAD_REQUEST,e.getMessage());}
 @ExceptionHandler(ForbiddenException.class) public ResponseEntity<Map<String,Object>> forbidden(ForbiddenException e){return response(HttpStatus.FORBIDDEN,e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) public ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException e){String m=e.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage).findFirst().orElse("Validation failed");return response(HttpStatus.BAD_REQUEST,m);}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,Object>> conflict(DataIntegrityViolationException e){return response(HttpStatus.CONFLICT,"Record already exists or violates a database constraint");}
 private ResponseEntity<Map<String,Object>> response(HttpStatus s,String m){Map<String,Object>b=new LinkedHashMap<>();b.put("timestamp",LocalDateTime.now());b.put("status",s.value());b.put("error",s.getReasonPhrase());b.put("message",m);return ResponseEntity.status(s).body(b);}
}