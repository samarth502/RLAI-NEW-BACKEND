package com.example.ialr.Controller;//package com.rightleft.contact.controller;

import com.example.ialr.Dto.ContactRequest;
import com.example.ialr.Entity.ContactMessage;
import com.example.ialr.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @PostMapping(path = "/CreateContact")
    @ResponseStatus(HttpStatus.CREATED)
    public ContactMessage create(@Valid @RequestBody ContactRequest request) {
        return service.create(request);
    }

}
