package com.bhupendra.journalApp.controller;

import com.bhupendra.journalApp.api.response.WeatherResponse;
import com.bhupendra.journalApp.entity.JournalEntry;
import com.bhupendra.journalApp.entity.User;
import com.bhupendra.journalApp.service.JournalEntryService;
import com.bhupendra.journalApp.service.UserService;
import com.bhupendra.journalApp.service.WeatherService;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/get-all-user")
    public List<User> getAllUsers(){
        return userService.getAll();
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user){
        userService.saveEntry(user);
    }

    @PutMapping("/update-user/{userName}")
    public ResponseEntity<?> updateUser(@RequestBody User user, @PathVariable String userName){
        User userInDb = userService.findByUserName(userName);
        if(userInDb!=null ){
            userInDb.setUserName(user.getUserName());
            userInDb.setPassword(user.getPassword());
            userService.saveEntry(userInDb);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //TODO: Delete user by id

    @GetMapping("/greeting")
    public ResponseEntity<?> greetings(@RequestParam("id") String userId){
        ObjectId userObjectId = new ObjectId(userId); // convert String to ObjectId
        Optional <User>  foundUser = userService.findById(userObjectId);
        if(foundUser.isPresent()){
            String name = foundUser.get().getUserName();
            WeatherResponse weatherResponse = weatherService.getWeather("Mumbai");
            String greeting ="";
            if(weatherResponse!=null){
                greeting = ", weather feels like "+ weatherResponse.getCurrent().getFeelslike();
            }
            return new ResponseEntity<>("Hi " + name + greeting , HttpStatus.OK);
        }else{
            System.out.println("in else");
            return ResponseEntity.noContent().build(); // returns 404 if not found
        }
    }
}
