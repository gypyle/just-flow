package com.cabbage.flow.rule;

import com.cabbage.flow.port.TaskPort;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class AssignmentStrategyRegistry {
    private final Map<String, AssignmentStrategy> registry = new ConcurrentHashMap<>();

    public AssignmentStrategyRegistry() {
        registry.put("direct", (task, ctx) -> task.assignee() == null ? List.of() : List.of(task.assignee()));
    }

    public void register(String code, AssignmentStrategy strategy) {
        registry.put(code, strategy);
    }

    public void unregister(String code) {
        registry.remove(code);
    }

    public Set<String> list() { return Collections.unmodifiableSet(registry.keySet()); }

    public List<String> evaluate(String code, TaskPort.TaskView task, Map<String, Object> context) {
        AssignmentStrategy s = registry.get(code);
        if (s == null) return List.of();
        return s.assign(task, context == null ? Map.of() : context);
    }
}