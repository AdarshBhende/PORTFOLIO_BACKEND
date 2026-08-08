-- This file runs automatically on startup (because of spring.sql.init.mode=always)
-- and seeds the H2 database, so your API has real data the moment it boots.

INSERT INTO skills (id, name, category, proficiency) VALUES
 (1, 'Java', 'Language', 90),
 (2, 'Spring Boot', 'Backend', 88),
 (3, 'Angular', 'Frontend', 85),
 (4, 'AngularJS', 'Frontend', 75),
 (5, 'C++', 'Language', 80),
 (6, 'REST APIs', 'Backend', 88),
 (7, 'SQL', 'Database', 82),
 (8, 'Git', 'Tooling', 85);

INSERT INTO projects (id, title, description, tech_stack, repo_url, live_url, display_order, challenge, approach, architecture_notes, highlights) VALUES
    (1, 'Portfolio Site (this one)',
     'Animated full-stack portfolio: Angular front end talking to a Spring Boot REST API.',
     'Angular,Spring Boot,H2,TypeScript',
     'https://github.com/yourname/portfolio', '', 1,
     'Most portfolios are static HTML with no real engineering behind them — I wanted something that actually demonstrates full-stack skill, not just describes it.',
     'Built a genuine client-server split: Angular consumes a versioned REST API instead of hardcoding content, so updating a project here means editing a database row, not redeploying the frontend.',
     'Angular (standalone components) -> HttpClient -> Spring Boot REST API -> Spring Data JPA -> H2/Postgres. DTOs decouple the API contract from the database schema.',
     'DTO-based API design,Global exception handling,JUnit + Mockito test coverage,JWT-secured admin routes');