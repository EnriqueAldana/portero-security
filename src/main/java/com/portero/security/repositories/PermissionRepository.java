package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.Permission;

public interface PermissionRepository extends MongoRepository<Permission, String> {

}
