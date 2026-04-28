package com.JDevRohanY.controllers;

import com.JDevRohanY.dtos.LogCallRequestDto;
import com.JDevRohanY.dtos.LogCallResponseDto;
import com.JDevRohanY.services.CallService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CallController {
    private final CallService callService;

    public CallController(CallService callService) {
        this.callService = callService;
    }

    @PostMapping("/calls")
    public ResponseEntity<LogCallResponseDto> logCall(@RequestBody LogCallRequestDto requestDto){
        String agentId = requestDto.getAgentId();
        long customerId = Long.parseLong(requestDto.getCustomerId());
        int durationSeconds = requestDto.getDurationSeconds();
        String sentiments = requestDto.getSentiments();
        int score = requestDto.getScore();

        callService.checkAndLogCall(agentId, customerId, durationSeconds, sentiments, score);
        return ResponseEntity.status(HttpStatus.OK).body(new LogCallResponseDto("Call Logged"));
    }
}
