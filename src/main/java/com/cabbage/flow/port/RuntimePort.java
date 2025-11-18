package com.cabbage.flow.port;

import java.util.Map;

public interface RuntimePort {
    String start(String processDefinitionKey, String businessRef, String tenantId, Map<String, Object> variables);
    void terminate(String instanceId, String reason);
    void suspend(String instanceId);
    InstanceSnapshot get(String instanceId);

    record InstanceSnapshot(String id, String definitionId, String name, String businessKey, String tenantId, String state) {}
}