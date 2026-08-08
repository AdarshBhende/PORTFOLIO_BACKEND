package com.portfolio.backend.service;

import com.portfolio.backend.dto.ContactRequest;
import com.portfolio.backend.dto.ContactResponse;
import com.portfolio.backend.model.ContactMessage;
import com.portfolio.backend.repository.ContactMessageRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.util.ReflectionTestUtils;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactMessageRepository repository;

    @Mock
    private JavaMailSender mailSender; // fake mail sender - no real email goes out during tests

    @Test
    void save_persistsMessageAndSendsNotificationEmail() {
        ContactService service = new ContactService(repository, mailSender);
        // @Value("${spring.mail.username}") only gets filled in by real Spring -
        // in a plain unit test we set it manually with ReflectionTestUtils.
        ReflectionTestUtils.setField(service, "notifyAddress", "me@example.com");

        ContactMessage saved = new ContactMessage();
        saved.setId(42L);
        saved.setName("Adarsh");
        saved.setEmail("adarsh@example.com");
        saved.setMessage("Loved your portfolio, let's talk!");
        when(repository.save(any(ContactMessage.class))).thenReturn(saved);

        ContactRequest request = new ContactRequest("Adarsh", "adarsh@example.com", "Loved your portfolio, let's talk!");
        ContactResponse response = service.save(request);

        assertThat(response.id()).isEqualTo(42L);
        assertThat(response.status()).isEqualTo("received");

        // "verify" checks a mock method was actually called - confirms the
        // email-sending code path really ran, not just that it compiled.
        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
        verify(repository, times(1)).save(any(ContactMessage.class));
    }
}