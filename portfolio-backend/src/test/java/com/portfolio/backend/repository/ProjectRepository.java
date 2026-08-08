package com.portfolio.backend.repository;

import com.portfolio.backend.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    // Spring Data JPA parses this method NAME and writes the query for you:
    // "findAllByOrderByDisplayOrderAsc" -> SELECT * FROM projects ORDER BY display_order ASC
    List<Project> findAllByOrderByDisplayOrderAsc();
}
