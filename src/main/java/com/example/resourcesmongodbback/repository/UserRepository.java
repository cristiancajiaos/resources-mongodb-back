package com.example.resourcesmongodbback.repository;

import com.example.resourcesmongodbback.document.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

}
