package com.cabbage.flow.api.dto;

public record DeployRequest(String name, String tenantId, String bpmnXml) {}