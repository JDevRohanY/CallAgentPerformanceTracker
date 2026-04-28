package com.JDevRohanY.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogCallRequestDto {
    String agentId;
    String customerId;
    int durationSeconds;
    String sentiments;
    int score;
}
