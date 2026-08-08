package com.portfolio.backend.service;

import com.portfolio.backend.dto.SkillResponse;
import com.portfolio.backend.model.Skill;
import com.portfolio.backend.repository.ProjectRepository;
import com.portfolio.backend.repository.SkillRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

// @ExtendWith(MockitoExtension.class) — NOT @SpringBootTest. This test
// never boots Spring at all; Mockito builds fake ("mock") repositories in
// plain Java. That's why it runs in milliseconds instead of seconds — you
// want most of your tests to be this kind, and only a few full-Spring ones.
@ExtendWith(MockitoExtension.class)
public class PortfolioServiceTest {

    @Mock
    private SkillRepository skillRepository; // a fake - we control exactly what it returns

    @Mock
    private ProjectRepository projectRepository;

    // Mockito creates PortfolioService and injects the two @Mocks above into
    // its constructor automatically - no need to `new PortfolioService(...)` by hand.
    private PortfolioService service;

    @Test
    void getAllSkills_mapsEntityToResponseDto() {
        service = new PortfolioService(skillRepository, projectRepository);

        Skill java = new Skill();
        java.setId(1L);
        java.setName("Java");
        java.setCategory("Language");
        java.setProficiency(90);

        // "when this exact method is called, return this fake data" -
        // the real database is never touched.
        when(skillRepository.findAll()).thenReturn(List.of(java));

        List<SkillResponse> result = service.getAllSkills();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).name()).isEqualTo("Java");
        assertThat(result.get(0).proficiency()).isEqualTo(90);
    }
}