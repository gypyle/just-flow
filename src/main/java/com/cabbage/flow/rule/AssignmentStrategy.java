package com.cabbage.flow.rule;

import com.cabbage.flow.port.TaskPort;
import java.util.List;
import java.util.Map;

public interface AssignmentStrategy {
    List<String> assign(TaskPort.TaskView task, Map<String, Object> context);
}