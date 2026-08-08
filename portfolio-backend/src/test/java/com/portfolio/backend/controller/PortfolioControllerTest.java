//package com.portfolio.backend.controller;
//
//import com.portfolio.backend.dto.ProjectResponse;
//import com.portfolio.backend.dto.SkillResponse;
//import com.portfolio.backend.service.PortfolioServiceTest;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//public class ContactControllerTest {
//    private final PortfolioServiceTest portfolioService;
//
//    public PortfolioControllerTest(PortfolioServiceTest portfolioService) {
//        this.portfolioService = portfolioService;
//    }
//
//    @GetMapping("/skills")
//    public List<SkillResponse> getSkills() {
//        return portfolioService.getAllSkills();
//    }
//
//    @GetMapping("/projects")
//    public List<ProjectResponse> getProjects() {
//        return portfolioService.getAllProjects();
//    }
//}