package com.devesh.product.dto.customRes;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Data
public class MainRes {

    private String responceCode;
    private String message;
    private LocalDateTime timeStamp;

    public MainRes() {
    }

    public MainRes(String responceCode, String message, LocalDateTime timeStamp) {
        this.responceCode = responceCode;
        this.message = message;
        this.timeStamp = timeStamp;
    }

    public String getResponceCode() {
        return responceCode;
    }

    public void setResponceCode(String responceCode) {
        this.responceCode = responceCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
