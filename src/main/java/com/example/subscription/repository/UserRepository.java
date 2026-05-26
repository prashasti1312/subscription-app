package com.example.subscription.repository;

import com.example.subscription.entity.UserEntity;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository
        extends MongoRepository<UserEntity, String> {

    Optional<UserEntity> findByUserPhone(
            String userPhone);
}