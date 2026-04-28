package com.JDevRohanY.repositories;

import com.JDevRohanY.models.Call;
import com.JDevRohanY.models.CallSentiments;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CallRepository {
    //Log all the calls for a particular agent
    Map<String, List<Call>> callRepository = new HashMap<>();

    public void logCall(String id, Call call){
        callRepository.computeIfAbsent(id, k -> new ArrayList<>()).add(call);
    }
}
