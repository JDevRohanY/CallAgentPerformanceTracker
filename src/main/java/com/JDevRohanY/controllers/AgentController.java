package com.JDevRohanY.controllers;

import com.JDevRohanY.dtos.RegisterAgentRequestDto;
import com.JDevRohanY.dtos.RegisterAgentResponseDto;
import com.JDevRohanY.dtos.UpdateAgentStatusRequestDto;
import com.JDevRohanY.dtos.UpdateAgentStatusResponseDto;
import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;
import com.JDevRohanY.services.AgentService;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class AgentController {
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/agents")
    public RegisterAgentResponseDto registerAgent(RegisterAgentRequestDto requestDto){
        String name = requestDto.getName();
        String email = requestDto.getEmail();

        Agent agent = agentService.registerAgent(name, email);
        RegisterAgentResponseDto responseDto = new RegisterAgentResponseDto();
        responseDto.setId(agent.getId());
        responseDto.setName(agent.getName());
        responseDto.setEmail(agent.getEmail());
        responseDto.setStatus(AgentStatus.INACTIVE.toString());
        return responseDto;
    }

    @PatchMapping("/agents/{id}/status")
    public UpdateAgentStatusResponseDto updateStatus(@RequestParam long id, UpdateAgentStatusRequestDto requestDto){
        AgentStatus agentStatus = Objects.equals(requestDto.getStatus(), AgentStatus.ACTIVE.toString()) ?AgentStatus.ACTIVE:AgentStatus.INACTIVE;
        Agent agent = agentService.updateStatus(id, agentStatus);
        UpdateAgentStatusResponseDto responseDto = new UpdateAgentStatusResponseDto();
        responseDto.setId(Long.toString(agent.getId()));
        responseDto.setStatus(agent.getAgentStatus().toString());
        return responseDto;
    }

}
