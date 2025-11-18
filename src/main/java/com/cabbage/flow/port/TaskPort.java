package com.cabbage.flow.port;

import java.util.List;
import java.util.Map;

public interface TaskPort {
    List<TaskView> list(String assignee, String candidateUser, String instanceId);
    void claim(String taskId, String userId);
    void complete(String taskId, Map<String, Object> variables);

    record TaskView(String id, String name, String assignee, String owner, String processInstanceId, String processDefinitionId, String tenantId) {}
}