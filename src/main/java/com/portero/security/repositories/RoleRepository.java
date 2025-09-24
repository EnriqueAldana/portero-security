package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.Role;

public interface RoleRepository extends MongoRepository<Role, String> {

}
