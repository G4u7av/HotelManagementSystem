package com.hotelmanagment.hotel.exception;

import com.hotelmanagment.hotel.common.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ErrorResponse> onMissing(
      ResourceNotFoundException ex, HttpServletRequest req) {
    return ResponseEntity.status(404)
        .body(
            new ErrorResponse(
                LocalDateTime.now(), 404, "Not Found", ex.getMessage(), req.getRequestURI()));
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<ErrorResponse> onUnauthorized(
      ResourceNotFoundException ex, HttpServletRequest req) {
    return ResponseEntity.status(401)
        .body(
            new ErrorResponse(
                LocalDateTime.now(), 401, "Unauthorized", ex.getMessage(), req.getRequestURI()));
  }

  @ExceptionHandler(ForbiddenException.class)
  public ResponseEntity<ErrorResponse> onForbidden(
      ResourceNotFoundException ex, HttpServletRequest req) {
    return ResponseEntity.status(403)
        .body(
            new ErrorResponse(
                LocalDateTime.now(), 403, "Forbidden", ex.getMessage(), req.getRequestURI()));
  }
}
