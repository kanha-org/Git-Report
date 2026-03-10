package com.ai.cloudEagle.githubreport.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.cloudEagle.githubreport.dto.AccessReportDto;
import com.ai.cloudEagle.githubreport.dto.UserAccessDto;
import com.ai.cloudEagle.githubreport.service.AccessReportService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AccessReportController {

    private final AccessReportService service;

    /**
     * Generate full access report for organization
     */
    @GetMapping("/access-report/{org}")
    public AccessReportDto getFullReport(@PathVariable String org) {
        return service.generateReport(org);
    }

    /**
     * Get summary only
     */
    @GetMapping("/access-report/{org}/summary")
    public AccessReportDto.ReportSummary getSummary(@PathVariable String org) {
        return service.generateReport(org).getSummary();
    }

    /**
     * Get all users with repository access
     */
    @GetMapping("/access-report/{org}/users")
    public List<UserAccessDto> getAllUsers(@PathVariable String org) {
        return service.generateReport(org).getUsers();
    }

    /**
     * Get repositories accessible by a specific user
     */
    @GetMapping("/access-report/{org}/users/{username}")
    public UserAccessDto getUserRepositories(
            @PathVariable String org,
            @PathVariable String username) {

        return service.generateReport(org)
                .getUsers()
                .stream()
                .filter(user -> user.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }

    /**
     * Simple health check endpoint
     */
    @GetMapping("/health")
    public String health() {
        return "GitHub Access Report Service is running";
    }
}