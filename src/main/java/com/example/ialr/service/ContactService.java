package com.example.ialr.service;//package com.rightleft.contact.service;
//
//import com.rightleft.contact.dto.ContactRequest;
//import com.rightleft.contact.entity.ContactMessage;

import com.example.ialr.Dto.ContactRequest;
import com.example.ialr.Entity.ContactMessage;

import java.util.List;

public interface ContactService {
    ContactMessage create(ContactRequest request);
    List<ContactMessage> getAll();
    ContactMessage getById(String id);
    void deleteById(String id);
}
