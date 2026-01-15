package com.bhupendra.journalApp.repository;

import com.bhupendra.journalApp.entity.JournalEntry;
import com.bhupendra.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUserName(String username);

}
