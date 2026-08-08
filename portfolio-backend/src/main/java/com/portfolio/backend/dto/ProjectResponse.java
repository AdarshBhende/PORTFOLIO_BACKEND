package com.portfolio.backend.dto;

import java.util.List;

public record ProjectResponse(
        Long id,
        String title,
        String description,
        List<String> techStack,
        String repoUrl,
        String liveUrl,
        String challenge,
        String approach,
        String architectureNotes,
        List<String> highlights
) {
}