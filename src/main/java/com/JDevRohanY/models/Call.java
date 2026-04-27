package com.JDevRohanY.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Call extends BaseModel{
    long agentId;
    long customerId;
    int durationSeconds;
    CallSentiments callSentiments;
    int score;
}
