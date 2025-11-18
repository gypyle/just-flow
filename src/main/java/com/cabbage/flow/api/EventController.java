package com.cabbage.flow.api;

import com.cabbage.flow.event.EventBus;
import com.cabbage.flow.api.dto.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class EventController {
    private final EventBus bus;

    public EventController(EventBus bus) {
        this.bus = bus;
    }

    @PostMapping("/webhooks")
    public ApiResponse<String> register(@RequestBody Map<String, String> body) {
        String url = body.get("url");
        String id = bus.register(url);
        return ApiResponse.ok(id);
    }

    @DeleteMapping("/webhooks/{id}")
    public ApiResponse<Void> unregister(@PathVariable("id") String id) {
        bus.unregister(id);
        return ApiResponse.ok(null);
    }

    @GetMapping("/webhooks")
    public ApiResponse<Map<String, String>> list() {
        return ApiResponse.ok(bus.list());
    }
}