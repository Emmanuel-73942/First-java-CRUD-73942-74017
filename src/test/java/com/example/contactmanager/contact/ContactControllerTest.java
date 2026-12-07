package com.example.contactmanager.contact;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ContactRepository contacts;

    @BeforeEach
    void clearContacts() {
        contacts.deleteAll();
    }

    @Test
    void contactCanBeCreatedEditedAndDeleted() throws Exception {
        mockMvc.perform(post("/contacts")
                        .param("name", "Alex Example")
                        .param("email", "alex@example.com")
                        .param("phone", "555-0100"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Contact saved = contacts.findAll().get(0);
        assertThat(saved.getName()).isEqualTo("Alex Example");

        mockMvc.perform(get("/contacts/{id}/edit", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("contacts/form"));

        mockMvc.perform(post("/contacts/{id}", saved.getId())
                        .param("name", "Alex Updated")
                        .param("email", "updated@example.com")
                        .param("phone", "555-0101"))
                .andExpect(status().is3xxRedirection());

        assertThat(contacts.findById(saved.getId()).orElseThrow().getName())
                .isEqualTo("Alex Updated");

        mockMvc.perform(post("/contacts/{id}/delete", saved.getId()))
                .andExpect(status().is3xxRedirection());

        assertThat(contacts.findById(saved.getId())).isEmpty();
    }

    @Test
    void invalidContactIsNotSaved() throws Exception {
        mockMvc.perform(post("/contacts")
                        .param("name", "")
                        .param("email", "not-an-email"))
                .andExpect(status().isOk())
                .andExpect(view().name("contacts/form"));

        assertThat(contacts.count()).isZero();
    }
}
