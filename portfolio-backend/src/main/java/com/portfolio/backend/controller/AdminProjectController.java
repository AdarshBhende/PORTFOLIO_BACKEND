package com.portfolio.backend.controller;

import com.portfolio.backend.model.Project;
import com.portfolio.backend.repository.ProjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.NoSuchElementException;

// Everything here sits under /api/admin/** which SecurityConfig marked
// .authenticated() - the JwtAuthFilter must have already accepted a valid
// token, or these methods are never reached (Spring returns 403 first).
@RestController
@RequestMapping("/api/admin/projects")
public class AdminProjectController {

    private final ProjectRepository projectRepository;

    public AdminProjectController(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @PostMapping
    public ResponseEntity<Project> create(@Valid @RequestBody Project project) {
        project.setId(null); // let the DB assign a fresh id, ignore anything the client sent
        return ResponseEntity.ok(projectRepository.save(project));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> update(@PathVariable Long id, @Valid @RequestBody Project updated) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Project " + id + " not found"));

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setTechStack(updated.getTechStack());
        existing.setRepoUrl(updated.getRepoUrl());
        existing.setLiveUrl(updated.getLiveUrl());
        existing.setDisplayOrder(updated.getDisplayOrder());
        existing.setChallenge(updated.getChallenge());
        existing.setApproach(updated.getApproach());
        existing.setArchitectureNotes(updated.getArchitectureNotes());
        existing.setHighlights(updated.getHighlights());

        return ResponseEntity.ok(projectRepository.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        projectRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}