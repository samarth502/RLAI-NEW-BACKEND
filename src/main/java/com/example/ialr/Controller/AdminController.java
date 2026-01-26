package com.example.ialr.Controller;//package com.example.ialr.controller;

import com.example.ialr.Entity.ContactMessage;
import com.example.ialr.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final ContactService service;

    public AdminController(ContactService service) {
        this.service = service;
    }

    @GetMapping("/contacts")
    public List<ContactMessage> getAllContacts() {
        return service.getAll();
    }

    @DeleteMapping("/contacts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteContact(@PathVariable String id) {
        service.deleteById(id);
    }

    @DeleteMapping(path = "/deleteContact/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }
}
