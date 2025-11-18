package com.cabbage.flow.adapter.flowable;

import com.cabbage.flow.port.TaskPort;
import org.flowable.engine.ProcessEngine;
import org.flowable.task.api.Task;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class FlowableTaskAdapter implements TaskPort {
    private final ProcessEngine processEngine;

    public FlowableTaskAdapter(ProcessEngine processEngine) {
        this.processEngine = processEngine;
    }

    @Override
    public List<TaskView> list(String assignee, String candidateUser, String instanceId) {
        var q = processEngine.getTaskService().createTaskQuery();
        if (assignee != null && !assignee.isBlank()) {
            q.taskAssignee(assignee);
        }
        if (candidateUser != null && !candidateUser.isBlank()) {
            q.taskCandidateUser(candidateUser);
        }
        if (instanceId != null && !instanceId.isBlank()) {
            q.processInstanceId(instanceId);
        }
        List<Task> tasks = q.list();
        return tasks.stream().map(t -> new TaskView(
                t.getId(),
                t.getName(),
                t.getAssignee(),
                t.getOwner(),
                t.getProcessInstanceId(),
                t.getProcessDefinitionId(),
                t.getTenantId()
        )).collect(Collectors.toList());
    }

    @Override
    public void claim(String taskId, String userId) {
        processEngine.getTaskService().claim(taskId, userId);
    }

    @Override
    public void complete(String taskId, Map<String, Object> variables) {
        processEngine.getTaskService().complete(taskId, variables == null ? Map.of() : variables);
    }
}