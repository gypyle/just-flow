package com.cabbage.flow.app;

import com.cabbage.flow.port.RuntimePort;
import com.cabbage.flow.port.TaskPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class WorkflowFacade {
    private final RuntimePort runtimePort;
    private final TaskPort taskPort;

    public WorkflowFacade(RuntimePort runtimePort, TaskPort taskPort) {
        this.runtimePort = runtimePort;
        this.taskPort = taskPort;
    }

    public String startInstance(String defKey, String bizRef, String tenantId, Map<String, Object> vars) {
        return runtimePort.start(defKey, bizRef, tenantId, vars);
    }

    public void terminateInstance(String instanceId, String reason) {
        runtimePort.terminate(instanceId, reason);
    }

    public RuntimePort.InstanceSnapshot getInstance(String instanceId) {
        return runtimePort.get(instanceId);
    }

    public List<TaskPort.TaskView> listTasks(String assignee, String candidateUser, String instanceId) {
        return taskPort.list(assignee, candidateUser, instanceId);
    }

    public void claimTask(String taskId, String userId) {
        taskPort.claim(taskId, userId);
    }

    public void completeTask(String taskId, Map<String, Object> vars) {
        taskPort.complete(taskId, vars);
    }
}