package com.cabbage.flow.api;

import com.cabbage.flow.api.dto.ApiResponse;
import com.cabbage.flow.api.dto.DeployRequest;
import com.cabbage.flow.app.ModelDeploymentService;
import org.flowable.engine.repository.Deployment;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ModelDeploymentController {
    private final ModelDeploymentService service;

    public ModelDeploymentController(ModelDeploymentService service) {
        this.service = service;
    }

    @PostMapping("/deployments")
    public ApiResponse<String> deploy(@RequestBody DeployRequest req) {
        return ApiResponse.ok(service.deploy(req.name(), req.tenantId(), req.bpmnXml()));
    }

    @GetMapping("/deployments")
    public ApiResponse<List<Deployment>> list() {
        return ApiResponse.ok(service.list());
    }

    @PostMapping("/deployments/{id}/rollback")
    public ApiResponse<String> rollback(@PathVariable("id") String id) {
        return ApiResponse.ok(service.rollback(id));
    }
}