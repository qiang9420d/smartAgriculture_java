package com.ruoyi.common.utils.mqtt;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class MqttResponseCache {
    // key: requestId, value: 收到的 payload
    private final Map<String, String> responseMap = new ConcurrentHashMap<>();

    public void put(String requestId, String payload) {
        responseMap.put(requestId, payload);
    }

    public String getAndRemove(String requestId) {
        return responseMap.remove(requestId);
    }
}