package com.cabbage.flow.api.dto;

import java.util.Map;

public record StartInstanceRequest(String processDefinitionKey, String businessRef, String tenantId, Map<String, Object> variables) {}