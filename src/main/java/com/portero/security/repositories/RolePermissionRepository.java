package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.RolePermission;

public interface RolePermissionRepository extends MongoRepository<RolePermission, String> {

}
