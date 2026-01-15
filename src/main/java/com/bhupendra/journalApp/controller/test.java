package com.bhupendra.journalApp.controller;

import com.bhupendra.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/_journal")
public class test {

    private Map<Long,JournalEntry> journalEntries = new HashMap<>();
    @GetMapping("/get-journal-entries")
    public List<JournalEntry> getAll(){
        return new ArrayList<>(journalEntries.values());
    }

    @PostMapping("create-entry")
    public boolean createEntry(@RequestBody JournalEntry myjournalEntry){
//        journalEntries.put(myjournalEntry.getId(), myjournalEntry);
        return true;
    }


    @GetMapping("/specfic-entry/id/{entryId}")
    public JournalEntry getJournalEntryById(@PathVariable Long entryId){
        return journalEntries.get(entryId);
    }

    @DeleteMapping("/remove-entry/id/{entryId}")
    public JournalEntry deleteJournalEntryById(@PathVariable Long entryId){
        return journalEntries.remove(entryId);
    }


    @PutMapping("/update-entry/id/{id}")
    public JournalEntry updateJournalEntryById(@PathVariable Long id,@RequestBody JournalEntry myjournalEntry){
        return journalEntries.put(id,myjournalEntry);
    }

}
