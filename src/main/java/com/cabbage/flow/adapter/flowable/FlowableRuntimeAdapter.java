package com.cabbage.flow.adapter.flowable;

import com.cabbage.flow.port.RuntimePort;
import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FlowableRuntimeAdapter implements RuntimePort {
    private final ProcessEngine processEngine;

    public FlowableRuntimeAdapter(ProcessEngine processEngine) {
        this.processEngine = processEngine;
    }

    @Override
    public String start(String processDefinitionKey, String businessRef, String tenantId, Map<String, Object> variables) {
        RuntimeService runtimeService = processEngine.getRuntimeService();
        var builder = runtimeService.createProcessInstanceBuilder()
                .processDefinitionKey(processDefinitionKey)
                .businessKey(businessRef)
                .variables(variables == null ? Map.of() : variables);
        if (tenantId != null && !tenantId.isBlank()) {
            builder.tenantId(tenantId);
        }
        ProcessInstance instance = builder.start();
        return instance.getId();
    }

    @Override
    public void terminate(String instanceId, String reason) {
        processEngine.getRuntimeService().deleteProcessInstance(instanceId, reason == null ? "terminated" : reason);
    }

    @Override
    public void suspend(String instanceId) {
        processEngine.getRuntimeService().suspendProcessInstanceById(instanceId);
    }

    @Override
    public RuntimePort.InstanceSnapshot get(String instanceId) {
        var query = processEngine.getRuntimeService().createProcessInstanceQuery().processInstanceId(instanceId);
        ProcessInstance pi = query.singleResult();
        if (pi == null) return null;
        String state = pi.isSuspended() ? "SUSPENDED" : "RUNNING";
        return new RuntimePort.InstanceSnapshot(pi.getId(), pi.getProcessDefinitionId(), pi.getName(), pi.getBusinessKey(), pi.getTenantId(), state);
    }
}