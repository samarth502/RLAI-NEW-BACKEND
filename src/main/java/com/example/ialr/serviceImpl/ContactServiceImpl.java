package com.example.ialr.serviceImpl;//package com.rightleft.contact.service;
//
//import com.rightleft.contact.dto.ContactRequest;
//import com.rightleft.contact.entity.ContactMessage;
//import com.rightleft.contact.repository.ContactRepository;
import com.example.ialr.Dto.ContactRequest;
import com.example.ialr.Entity.ContactMessage;
import com.example.ialr.Repository.ContactRepository;
import com.example.ialr.service.ContactService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository repo;

    public ContactServiceImpl(ContactRepository repo) {
        this.repo = repo;
    }

    @Override
    public ContactMessage create(ContactRequest request) {
        ContactMessage msg = new ContactMessage();
        msg.setName(request.getName());
        msg.setEmail(request.getEmail());
        msg.setSubject(request.getSubject());
        msg.setMessage(request.getMessage());
        msg.setService(request.getService());
        msg.setCreatedAt(Instant.now());
        return repo.save(msg);
    }

    @Override
    public List<ContactMessage> getAll() {
        return repo.findAll();
    }

    @Override
    public ContactMessage getById(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact message not found: " + id));
    }

    @Override
    public void deleteById(String id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Contact message not found: " + id);
        }
        repo.deleteById(id);
    }
}
