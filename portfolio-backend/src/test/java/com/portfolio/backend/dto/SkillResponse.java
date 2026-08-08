package com.portfolio.backend.dto;

// A "response DTO" (Data Transfer Object) — the shape we actually send to
// the client. It looks like Skill right now, but the point is: this class
// is OURS to control independently of the database table. If we add an
// internal-only column to Skill later (e.g. "createdBy"), it won't leak
// out just because it's on the entity.
public record SkillResponse(Long id, String name, String category, Integer proficiency) {
}