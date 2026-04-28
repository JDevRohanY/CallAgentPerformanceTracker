package com.JDevRohanY.services;

import com.JDevRohanY.exceptions.AgentNotActiveException;
import com.JDevRohanY.exceptions.AgentNotFoundException;
import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;
import com.JDevRohanY.models.Call;
import com.JDevRohanY.models.CallSentiments;
import com.JDevRohanY.repositories.AgentRepository;
import com.JDevRohanY.repositories.CallRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CallServiceImpl implements CallService {
    private final AgentRepository agentRepository;
    private final CallRepository callRepository;

    public CallServiceImpl(AgentRepository agentRepository, CallRepository callRepository) {
        this.agentRepository = agentRepository;
        this.callRepository = callRepository;
    }

    @Override
    public void checkAndLogCall(String id, long customerId, int durationSeconds, String sentiments, int score) {
        //check id exist or not
        Optional<Agent> optionalAgent = agentRepository.getAgent(id);

        //If agent is not found
        if(optionalAgent.isEmpty()){
            throw new AgentNotFoundException("Agent with ID : " + id + " not found");
        }

        //Check agent active or not
        Agent agent = optionalAgent.get();
        AgentStatus agentStatus = agent.getAgentStatus();
        if(agentStatus.equals(AgentStatus.INACTIVE)){
            throw new AgentNotActiveException("Agent with ID : " + id + " is INACTIVE.");
        }

        //Check the score and the duration
        if(score < 0 || score > 100){
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }

        if(durationSeconds <= 0){
            throw new IllegalArgumentException("Call duration must be positive");
        }

        //If agent is active... then log the call
        //Add the call to the call repository with the agent id
        Call call = new Call();
        call.setAgentId(id);
        call.setCustomerId(customerId);
        call.setDurationSeconds(durationSeconds);
        CallSentiments callSentiments = CallSentiments.valueOf(sentiments.toUpperCase());
        call.setCallSentiments(callSentiments);
        call.setScore(score);

        callRepository.logCall(id, call);
    }
}
