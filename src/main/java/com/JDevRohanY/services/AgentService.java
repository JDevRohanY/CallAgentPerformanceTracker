package com.JDevRohanY.services;

import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;
import org.springframework.stereotype.Service;

public interface AgentService {
    Agent registerAgent(String name, String email);

    Agent updateStatus(String id, AgentStatus agentStatus);
}
