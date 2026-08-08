package com.portfolio.backend.controller;

import com.portfolio.backend.dto.ProjectResponse;
import com.portfolio.backend.dto.SkillResponse;
import com.portfolio.backend.service.PortfolioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        System.out.println(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("yourRealPassword"));
        this.portfolioService = portfolioService;
    }

    @GetMapping("/skills")
    public List<SkillResponse> getSkills() {
        return portfolioService.getAllSkills();
    }

    @GetMapping("/projects")
    public List<ProjectResponse> getProjects() {
        return portfolioService.getAllProjects();
    }
    @GetMapping("/projects/{id}")
    public ProjectResponse getProject(@PathVariable Long id) {
        return portfolioService.getProjectById(id);
    }
}