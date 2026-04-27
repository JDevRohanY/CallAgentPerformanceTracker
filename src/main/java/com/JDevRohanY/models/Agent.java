package com.JDevRohanY.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Agent extends BaseModel{
    String name;
    String email;
    AgentStatus agentStatus;
}
