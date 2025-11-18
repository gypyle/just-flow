package com.cabbage.flow.event;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class EventBus {
    private final RestTemplate restTemplate = new RestTemplate();
    private final ConcurrentHashMap<String, String> webhooks = new ConcurrentHashMap<>();

    public String register(String url) {
        String id = UUID.randomUUID().toString();
        webhooks.put(id, url);
        return id;
    }

    public void unregister(String id) {
        webhooks.remove(id);
    }

    public Map<String, String> list() {
        return Map.copyOf(webhooks);
    }

    public void publish(WorkflowEvent event) {
        for (String url : webhooks.values()) {
            try {
                restTemplate.postForEntity(url, event, Void.class);
            } catch (Exception ignored) {}
        }
    }
}