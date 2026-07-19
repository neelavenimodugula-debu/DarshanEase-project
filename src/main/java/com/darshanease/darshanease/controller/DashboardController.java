package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@Tag(
        name = "Dashboard APIs",
        description = "Dashboard Statistics APIs"
)
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @Operation(summary = "Get Dashboard Statistics")
    @GetMapping("/dashboard")
    public Map<String, Long> getDashboard(
            @RequestHeader("Authorization") String token
    ) {

        return dashboardService.getDashboard();
    }
}