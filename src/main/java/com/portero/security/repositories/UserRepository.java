package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.User;

public interface UserRepository extends MongoRepository<User, String> {

}
