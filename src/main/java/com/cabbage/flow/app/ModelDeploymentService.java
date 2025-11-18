package com.cabbage.flow.app;

import org.flowable.engine.ProcessEngine;
import org.flowable.engine.RepositoryService;
import org.flowable.engine.repository.Deployment;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ModelDeploymentService {
    private final ProcessEngine processEngine;

    public ModelDeploymentService(ProcessEngine processEngine) {
        this.processEngine = processEngine;
    }

    public String deploy(String name, String tenantId, String bpmnXml) {
        RepositoryService rs = processEngine.getRepositoryService();
        var builder = rs.createDeployment().name(name).addString(name + ".bpmn20.xml", bpmnXml);
        if (tenantId != null && !tenantId.isBlank()) builder.tenantId(tenantId);
        Deployment d = builder.deploy();
        return d.getId();
    }

    public List<Deployment> list() {
        return processEngine.getRepositoryService().createDeploymentQuery().orderByDeploymentTime().desc().list();
    }

    public String rollback(String deploymentId) {
        RepositoryService rs = processEngine.getRepositoryService();
        List<String> names = rs.getDeploymentResourceNames(deploymentId);
        var builder = rs.createDeployment().name("rollback-" + deploymentId);
        for (String n : names) {
            try (var is = rs.getResourceAsStream(deploymentId, n)) {
                byte[] bytes = is.readAllBytes();
                builder.addString(n, new String(bytes, StandardCharsets.UTF_8));
            } catch (Exception ignored) {}
        }
        Deployment d = builder.deploy();
        return d.getId();
    }
}