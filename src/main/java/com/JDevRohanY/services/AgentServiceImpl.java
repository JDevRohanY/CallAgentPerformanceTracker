package com.JDevRohanY.services;

import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;
import com.JDevRohanY.repositories.AgentRepository;
import org.springframework.stereotype.Service;

@Service
public class AgentServiceImpl implements AgentService {

    private final AgentRepository agentRepository;

    public AgentServiceImpl(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    @Override
    public Agent registerAgent(String name, String email) {
        return agentRepository.addAgent(name, email);
    }

    @Override
    public Agent updateStatus(String id, AgentStatus agentStatus) {
        return agentRepository.updateStatus(id, agentStatus);
    }
}
