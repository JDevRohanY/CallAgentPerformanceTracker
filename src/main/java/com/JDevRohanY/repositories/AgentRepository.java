package com.JDevRohanY.repositories;

import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AgentRepository {
    Map<String, Agent> registeredAgents = new HashMap<>();

    public Agent addAgent(String name, String email){
        Agent agent = new Agent();
        String agentId = UUID.randomUUID().toString();
        agent.setName(name);
        agent.setEmail(email);
        agent.setId(agentId);
        agent.setCreatedAt(new Date());
        registeredAgents.put(agentId, agent);
        return agent;
    }

    public Agent updateStatus(String id, AgentStatus agentStatus){
        Agent agent = registeredAgents.get(id);
        agent.setAgentStatus(agentStatus);
        return agent;
    }

    public Optional<Agent> getAgent(String id){
        Agent agent = registeredAgents.get(id);
        return Optional.ofNullable(agent);
    }
}
