package com.cabbage.flow.adapter.flowable;

import com.cabbage.flow.event.EventBus;
import com.cabbage.flow.event.WorkflowEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEngineEntityEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEvent;
import org.flowable.common.engine.api.delegate.event.FlowableEventListener;
import org.flowable.common.engine.api.delegate.event.FlowableEventType;
import org.flowable.engine.runtime.ProcessInstance;
import org.flowable.task.api.Task;
import org.springframework.stereotype.Component;

@Component
public class FlowableEventAdapter implements FlowableEventListener {

    protected String onTransaction;

    private final EventBus bus;

    public FlowableEventAdapter(EventBus bus) {
        this.bus = bus;
    }

    @Override
    public void onEvent(FlowableEvent event) {
        FlowableEventType type = event.getType();
        String t = type.name();
        String pid = null;
        String pdid = null;
        String tid = null;
        String tenant = null;
        if (event instanceof FlowableEngineEntityEvent e) {
            Object entity = e.getEntity();
            if (entity instanceof ProcessInstance pi) {
                pid = pi.getId();
                pdid = pi.getProcessDefinitionId();
                tenant = pi.getTenantId();
            } else if (entity instanceof Task task) {
                tid = task.getId();
                pid = task.getProcessInstanceId();
                pdid = task.getProcessDefinitionId();
                tenant = task.getTenantId();
            }
        }
        bus.publish(new WorkflowEvent(t, pid, pdid, tid, tenant));
    }

    @Override
    public boolean isFailOnException() {
        return false;
    }

    @Override
    public boolean isFireOnTransactionLifecycleEvent() {
        return false;
    }

    @Override
    public String getOnTransaction() {
        return onTransaction;
    }
}