package com.example.CustomerManagement.common;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class CommonResponse {
    private String message;
    private HttpStatus status;
    private Object data;
}
