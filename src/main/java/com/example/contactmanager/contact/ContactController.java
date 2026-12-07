package com.example.contactmanager.contact;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class ContactController {

    private final ContactRepository contacts;

    public ContactController(ContactRepository contacts) {
        this.contacts = contacts;
    }

    @GetMapping("/")
    public String listContacts(Model model) {
        model.addAttribute("contacts", contacts.findAll());
        return "contacts/list";
    }

    @GetMapping("/contacts/new")
    public String newContact(Model model) {
        model.addAttribute("contact", new Contact());
        model.addAttribute("pageTitle", "Add contact");
        return "contacts/form";
    }

    @PostMapping("/contacts")
    public String createContact(@Valid @ModelAttribute Contact contact,
                                BindingResult bindingResult,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add contact");
            return "contacts/form";
        }

        contacts.save(new Contact(contact.getName(), contact.getEmail(), contact.getPhone()));
        return "redirect:/";
    }

    @GetMapping("/contacts/{id}/edit")
    public String editContact(@PathVariable Long id, Model model) {
        model.addAttribute("contact", findContact(id));
        model.addAttribute("pageTitle", "Edit contact");
        return "contacts/form";
    }

    @PostMapping("/contacts/{id}")
    public String updateContact(@PathVariable Long id,
                                @Valid @ModelAttribute Contact contact,
                                BindingResult bindingResult,
                                Model model) {
        Contact existingContact = findContact(id);
        if (bindingResult.hasErrors()) {
            contact.setId(id);
            model.addAttribute("pageTitle", "Edit contact");
            return "contacts/form";
        }

        existingContact.setName(contact.getName());
        existingContact.setEmail(contact.getEmail());
        existingContact.setPhone(contact.getPhone());
        contacts.save(existingContact);
        return "redirect:/";
    }

    @PostMapping("/contacts/{id}/delete")
    public String deleteContact(@PathVariable Long id) {
        contacts.delete(findContact(id));
        return "redirect:/";
    }

    private Contact findContact(Long id) {
        return contacts.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
