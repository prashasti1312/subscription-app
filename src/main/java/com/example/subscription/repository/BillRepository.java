package com.example.subscription.repository;

import com.example.subscription.entity.BillEntity;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BillRepository
        extends MongoRepository<BillEntity, String> {

 
    Optional<BillEntity> findByUserId(
            String userId);
}