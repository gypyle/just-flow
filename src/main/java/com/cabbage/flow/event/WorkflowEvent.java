package com.cabbage.flow.event;

public record WorkflowEvent(String type, String processInstanceId, String processDefinitionId, String taskId, String tenantId) {}