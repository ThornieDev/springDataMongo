package com.istad.spring.mongodb.springdatamongo.repository;

import com.istad.spring.mongodb.springdatamongo.domain.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // You can add custom queries if necessary
}
