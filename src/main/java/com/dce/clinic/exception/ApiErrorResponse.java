package com.dce.clinic.exception;

import java.time.Instant;
import java.util.List;

public class ApiErrorResponse {
  private final Instant timestamp;
  private final int status;
  private final String error;
  private final String message;
  private final List<String> details;
  private final String path;

  public ApiErrorResponse(
      Instant timestamp,
      int status,
      String error,
      String message,
      List<String> details,
      String path) {
    this.timestamp = timestamp;
    this.status = status;
    this.error = error;
    this.message = message;
    this.details = details;
    this.path = path;
  }

  public Instant getTimestamp() {
    return timestamp;
  }

  public int getStatus() {
    return status;
  }

  public String getError() {
    return error;
  }

  public String getMessage() {
    return message;
  }

  public List<String> getDetails() {
    return details;
  }

  public String getPath() {
    return path;
  }
}

