package com.JDevRohanY.services;

public interface CallService {
    void checkAndLogCall(String id, long customerId, int duration, String sentiment, int score);
}
