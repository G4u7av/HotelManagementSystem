package com.hotelmanagment.hotel.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

  private boolean success;
  private String message;
  private T data;
  private Object errors;
  Integer status;
  String error;
  String path;

  @Builder.Default private LocalDateTime timestamp = LocalDateTime.now();

  public static <T> ApiResponse<T> success(T data, String message) {
    return ApiResponse.<T>builder().success(true).message(message).data(data).build();
  }

  public static <T> ApiResponse<T> errror(T data, Object errors) {
    return ApiResponse.<T>builder().success(false).errors(errors).data(data).build();
  }
}
