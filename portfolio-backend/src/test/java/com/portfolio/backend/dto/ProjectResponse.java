package com.portfolio.backend.dto;

import java.util.List;

public record ProjectResponse(
        Long id,
        String title,
        String description,
        List<String> techStack, // note: List<String>, not the raw comma string — cleaner for the frontend
        String repoUrl,
        String liveUrl
) {
}