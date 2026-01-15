package com.bhupendra.journalApp.controller;

import com.bhupendra.journalApp.entity.JournalEntry;
import com.bhupendra.journalApp.entity.User;
import com.bhupendra.journalApp.service.JournalEntryService;
import com.bhupendra.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    public static final Logger logger = LoggerFactory.getLogger(JournalEntryController.class);
    @Autowired
    private JournalEntryService journalEntryService;

//    @Value("${spring.data.mongodb.database}")
//    private String mongoDBname;

    @Autowired
    private UserService userService;

    @GetMapping("/get-journal-entries/{userName}")
    public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String userName) {
        User user = userService.findByUserName(userName);

//        List<JournalEntry> all =  journalEntryService.getAll();
        List<JournalEntry> all = user.getJournalEntries();
        if(all !=null && !all.isEmpty()){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create-entry/{userName}")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myjournalEntry, @PathVariable String userName) {
       try{
//           logger.info("MongoDB Database Name = {}", mongoDBname);
           journalEntryService.saveEntry(myjournalEntry, userName);
           return new ResponseEntity<>(myjournalEntry, HttpStatus.CREATED);
       }catch (Exception e){
           return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       }
    }


    @GetMapping("/specfic-entry/id/{entryId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId entryId) {
        Optional<JournalEntry> journalEntry = journalEntryService.findById(entryId);
        logger.info("optionl", journalEntry);
        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/remove-entry/id/{userName}/{entryId}")
    public ResponseEntity<?> deleteJournalEntryById(@PathVariable ObjectId entryId, @PathVariable String userName) {
        logger.info("logging info ---->");
         journalEntryService.deleteById(entryId, userName);
         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PutMapping("/update-entry/id/{userName}/{id}")
    public ResponseEntity<?> updateJournalEntryById(@PathVariable ObjectId id,
                                                    @RequestBody JournalEntry newEntry,
                                                    @PathVariable String userName) {
        logger.info("in update method", id);
        JournalEntry oldEntry = journalEntryService.findById(id).orElse(null);
        if(oldEntry!=null){
            oldEntry.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : oldEntry.getTitle());
            oldEntry.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : oldEntry.getContent());
            journalEntryService.saveEntry(oldEntry);
            return new ResponseEntity<>(oldEntry, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
