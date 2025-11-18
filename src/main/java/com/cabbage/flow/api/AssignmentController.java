package com.cabbage.flow.api;

import com.cabbage.flow.api.dto.ApiResponse;
import com.cabbage.flow.port.TaskPort;
import com.cabbage.flow.rule.AssignmentStrategyRegistry;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class AssignmentController {
    private final AssignmentStrategyRegistry registry;
    private final TaskPort taskPort;

    public AssignmentController(AssignmentStrategyRegistry registry, TaskPort taskPort) {
        this.registry = registry;
        this.taskPort = taskPort;
    }

    @GetMapping("/assignment-strategies")
    public ApiResponse<Set<String>> list() {
        return ApiResponse.ok(registry.list());
    }

    @PostMapping("/assignment-strategies/{code}/evaluate")
    public ApiResponse<List<String>> eval(@PathVariable("code") String code, @RequestParam("taskId") String taskId, @RequestBody(required = false) Map<String, Object> ctx) {
        var tasks = taskPort.list(null, null, null);
        TaskPort.TaskView task = tasks.stream().filter(t -> t.id().equals(taskId)).findFirst().orElse(null);
        List<String> result = task == null ? List.of() : registry.evaluate(code, task, ctx == null ? Map.of() : ctx);
        return ApiResponse.ok(result);
    }
}