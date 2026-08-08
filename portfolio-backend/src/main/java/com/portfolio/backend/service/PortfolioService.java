package com.portfolio.backend.service;

import com.portfolio.backend.dto.ProjectResponse;
import com.portfolio.backend.dto.SkillResponse;
import com.portfolio.backend.model.Project;
import com.portfolio.backend.model.Skill;
import com.portfolio.backend.repository.ProjectRepository;
import com.portfolio.backend.repository.SkillRepository;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class PortfolioService {

    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;

    public PortfolioService(SkillRepository skillRepository, ProjectRepository projectRepository) {
        this.skillRepository = skillRepository;
        this.projectRepository = projectRepository;
    }

    public List<SkillResponse> getAllSkills() {
        return skillRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAllByOrderByDisplayOrderAsc().stream()
                .map(this::toResponse)
                .toList();
    }

    // ---- Mapping methods: entity -> DTO. This is where DB shape and API
    //      shape are deliberately decoupled. ----
    private SkillResponse toResponse(Skill skill) {
        return new SkillResponse(skill.getId(), skill.getName(), skill.getCategory(), skill.getProficiency());
    }

    private ProjectResponse toResponse(Project project) {
        List<String> tech = splitList(project.getTechStack());
        List<String> highlights = splitList(project.getHighlights());
        return new ProjectResponse(
                project.getId(), project.getTitle(), project.getDescription(),
                tech, project.getRepoUrl(), project.getLiveUrl(),
                project.getChallenge(), project.getApproach(),
                project.getArchitectureNotes(), highlights
        );
    }

    private List<String> splitList(String csv) {
        if (csv == null || csv.isBlank()) return List.of();
        return Arrays.stream(csv.split(",")).map(String::trim).toList();
    }

    public ProjectResponse getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new java.util.NoSuchElementException("Project " + id + " not found"));
        return toResponse(project);
    }
}