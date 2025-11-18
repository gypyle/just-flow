package com.cabbage.flow.api;

import com.cabbage.flow.api.dto.*;
import com.cabbage.flow.app.WorkflowFacade;
import com.cabbage.flow.port.RuntimePort;
import com.cabbage.flow.port.TaskPort;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class WorkflowController {
    private final WorkflowFacade facade;

    public WorkflowController(WorkflowFacade facade) {
        this.facade = facade;
    }

    @PostMapping("/instances")
    public ApiResponse<String> start(@RequestBody StartInstanceRequest req) {
        String id = facade.startInstance(req.processDefinitionKey(), req.businessRef(), req.tenantId(), req.variables());
        return ApiResponse.ok(id);
    }

    @PostMapping("/instances/{id}/terminate")
    public ApiResponse<Void> terminate(@PathVariable("id") String id, @RequestParam(value = "reason", required = false) String reason) {
        facade.terminateInstance(id, reason);
        return ApiResponse.ok(null);
    }

    @GetMapping("/instances/{id}")
    public ApiResponse<RuntimePort.InstanceSnapshot> get(@PathVariable("id") String id) {
        return ApiResponse.ok(facade.getInstance(id));
    }

    @GetMapping("/tasks")
    public ApiResponse<List<TaskPort.TaskView>> tasks(@RequestParam(value = "assignee", required = false) String assignee,
                                                      @RequestParam(value = "candidateUser", required = false) String candidateUser,
                                                      @RequestParam(value = "instanceId", required = false) String instanceId) {
        return ApiResponse.ok(facade.listTasks(assignee, candidateUser, instanceId));
    }

    @PostMapping("/tasks/{id}/claim")
    public ApiResponse<Void> claim(@PathVariable("id") String id, @RequestBody ClaimTaskRequest req) {
        facade.claimTask(id, req.userId());
        return ApiResponse.ok(null);
    }

    @PostMapping("/tasks/{id}/complete")
    public ApiResponse<Void> complete(@PathVariable("id") String id, @RequestBody CompleteTaskRequest req) {
        Map<String, Object> vars = req.variables();
        facade.completeTask(id, vars);
        return ApiResponse.ok(null);
    }
}