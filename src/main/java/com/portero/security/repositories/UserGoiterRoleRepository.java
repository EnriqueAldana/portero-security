package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.Goiter;
import com.portero.security.models.UserGoiter;
import com.portero.security.models.UserGoiterRole;

public interface UserGoiterRoleRepository extends MongoRepository<UserGoiterRole, String> {

}
