package com.bhupendra.journalApp.service;

import com.bhupendra.journalApp.controller.UserController;
import com.bhupendra.journalApp.entity.JournalEntry;
import com.bhupendra.journalApp.entity.User;
import com.bhupendra.journalApp.repository.JournalEntryRepository;
import com.bhupendra.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.bhupendra.journalApp.controller.JournalEntryController.logger;

@Component
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    public void saveEntry(User user ){
        try{
            userRepository.save(user);
        }catch (Exception e){

            logger.error("in save Entry..");
        }
    }

    public List<User> getAll(){
        return userRepository.findAll();
    }

    public Optional<User> findById(ObjectId id){
        return userRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }
}
