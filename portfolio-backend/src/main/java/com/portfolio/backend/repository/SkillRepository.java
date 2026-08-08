package com.portfolio.backend.repository;

import com.portfolio.backend.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;

// Extending JpaRepository gives you findAll(), findById(), save(), delete()
// etc. for FREE - no SQL, no implementation. Spring generates it at runtime.
// <Skill, Long> = entity type, and the type of its @Id field.
public interface SkillRepository extends JpaRepository<Skill, Long> {
}
