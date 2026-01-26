package com.example.ialr.Repository;//package ai.rightleft.repo;

//import ai.rightleft.model.CareerSubmission;
import com.example.ialr.Entity.CareerSubmission;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CareerRepo extends MongoRepository<CareerSubmission, String> {
    List<CareerSubmission> findAllByOrderByCreatedAtDesc();
    List<CareerSubmission> findByRoleAppliedOrderByCreatedAtDesc(String roleApplied);
}

