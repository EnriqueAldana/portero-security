package com.portero.security.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.portero.security.models.Goiter;

public interface GoiterRepository extends MongoRepository<Goiter, String> {

}
