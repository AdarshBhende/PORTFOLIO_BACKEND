package com.portfolio.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.backend.dto.ContactRequest;
import com.portfolio.backend.dto.ContactResponse;
import com.portfolio.backend.service.ContactService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// @WebMvcTest loads ONLY the web layer (controllers, JSON conversion,
// validation) - not the database, not services. Fast, and tests exactly
// what an HTTP client would experience.
@WebMvcTest(ContactController.class)
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc; // simulates HTTP requests without a real server/port

    @MockBean
    private ContactService contactService; // the real service is swapped for a fake bean here

    @Autowired
    private ObjectMapper objectMapper; // converts Java objects <-> JSON, same as Spring uses internally

    @Test
    void submitMessage_withValidData_returns201() throws Exception {
        ContactRequest request = new ContactRequest("Adarsh", "adarsh@example.com", "Interested in your work!");
        when(contactService.save(any(ContactRequest.class))).thenReturn(new ContactResponse(1L, "received"));

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("received"));
    }

    @Test
    void submitMessage_withBlankName_returns400WithFieldError() throws Exception {
        ContactRequest invalid = new ContactRequest("", "adarsh@example.com", "Interested in your work!");

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.name").exists());
    }

    @Test
    void submitMessage_withInvalidEmail_returns400() throws Exception {
        ContactRequest invalid = new ContactRequest("Adarsh", "not-an-email", "Interested in your work!");

        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.email").exists());
    }
}