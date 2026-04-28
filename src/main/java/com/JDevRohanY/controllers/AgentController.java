package com.JDevRohanY.controllers;

import com.JDevRohanY.dtos.RegisterAgentRequestDto;
import com.JDevRohanY.dtos.RegisterAgentResponseDto;
import com.JDevRohanY.dtos.UpdateAgentStatusRequestDto;
import com.JDevRohanY.dtos.UpdateAgentStatusResponseDto;
import com.JDevRohanY.models.Agent;
import com.JDevRohanY.models.AgentStatus;
import com.JDevRohanY.services.AgentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
public class AgentController {
    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/agents")
    public ResponseEntity<RegisterAgentResponseDto> registerAgent(@RequestBody RegisterAgentRequestDto requestDto) {
        String name = requestDto.getName();
        String email = requestDto.getEmail();

        Agent agent = agentService.registerAgent(name, email);
        RegisterAgentResponseDto responseDto = new RegisterAgentResponseDto();
        responseDto.setId(agent.getId());
        responseDto.setName(agent.getName());
        responseDto.setEmail(agent.getEmail());
        responseDto.setStatus(AgentStatus.INACTIVE.toString());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @PatchMapping("/agents/{id}/status")
    public ResponseEntity<UpdateAgentStatusResponseDto> updateStatus(@PathVariable String id, UpdateAgentStatusRequestDto requestDto) {
        AgentStatus agentStatus = Objects.equals(requestDto.getStatus(), AgentStatus.ACTIVE.toString()) ? AgentStatus.ACTIVE : AgentStatus.INACTIVE;
        Agent agent = agentService.updateStatus(id, agentStatus);

        UpdateAgentStatusResponseDto responseDto = new UpdateAgentStatusResponseDto();
        responseDto.setId(agent.getId());
        responseDto.setStatus(agent.getAgentStatus().toString());
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }


}
