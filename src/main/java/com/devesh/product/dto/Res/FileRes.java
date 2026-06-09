package com.devesh.product.dto.Res;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Data
public class FileRes {

    private String name;

    private String filePath;

    private LocalDateTime timeStamp;

    public FileRes() {
    }

    public FileRes(String name, LocalDateTime timeStamp,String filePath) {
        this.name = name;
        this.timeStamp = timeStamp;
        this.filePath=filePath;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
