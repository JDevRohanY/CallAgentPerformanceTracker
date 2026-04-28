package com.JDevRohanY.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogCallResponseDto {
    String log;
    public LogCallResponseDto(String log){
        this.log = log;
    }
}
