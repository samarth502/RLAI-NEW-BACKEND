package com.example.ialr.Repository;//package com.example.ialr.repo;

//import com.example.ialr.model.User;
import com.example.ialr.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepo extends MongoRepository<User, String> {
    Optional<User> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
}
