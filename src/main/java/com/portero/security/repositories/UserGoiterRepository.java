package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.Goiter;
import com.portero.security.models.UserGoiter;

public interface UserGoiterRepository extends MongoRepository<UserGoiter, String> {

}
