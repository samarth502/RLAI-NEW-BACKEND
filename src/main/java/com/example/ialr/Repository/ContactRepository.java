package com.example.ialr.Repository;//package com.rightleft.contact.repository;
//
//import com.rightleft.contact.entity.ContactMessage;
import com.example.ialr.Entity.ContactMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ContactRepository extends MongoRepository<ContactMessage, String> {
}
