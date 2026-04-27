package com.JDevRohanY.repositories;

import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;

import java.util.Date;
import java.util.HashMap;

public class AgentRepository {
    long agentId = 0;
    HashMap<Long, Agent> registeredAgents;

    public Agent addAgent(String name, String email){
        Agent agent = new Agent();
        agent.setName(name);
        agent.setEmail(email);
        agent.setId(agentId++);
        agent.setCreatedAt(new Date());
        registeredAgents.put(agentId, agent);
        return agent;
    }

    public Agent updateStatus(long id, AgentStatus agentStatus){
        Agent agent = registeredAgents.get(id);
        agent.setAgentStatus(agentStatus);
        return agent;
    }
}
