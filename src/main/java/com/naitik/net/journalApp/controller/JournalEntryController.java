package com.naitik.net.journalApp.controller;

import com.naitik.net.journalApp.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController //Used when the controller should return JSON/XML responses
@RequestMapping("/journals") // Add a base path for all endpoint inside this class
public class JournalEntryController {

    private Map<Long, JournalEntry> journalEntries = new HashMap<>();

    @GetMapping
    public List<JournalEntry> getAllEntries() {
        return new ArrayList<>(journalEntries.values());
    }

    /**
     *
     * @param newEntry @RequestBody it tells spring to take out the value from URL path and give it my method param.
     *                 HttpMessageConverter receive the request in spring and then it uses Jackson to covert the JSON to java object.
     * @return
     */
    //@RequestBody it tells spring to take the JSON request and convert it to java object that i can use
    @PostMapping
    public boolean createEntry(@RequestBody JournalEntry newEntry){
        journalEntries.put(newEntry.getId(),newEntry);
        return true;
    }

    @GetMapping("/id/{entryId}")
    public JournalEntry getEntryById(@PathVariable Long entryId){
        return journalEntries.get(entryId);
    }

    /**
     *
     * @param entryId @PathVariable it tells spring to take out the value from URL path and give it my method param.
     * @param updatedEntry
     * @return
     */
    @PutMapping("/id/{entryId}")
    public boolean updateEntryById(@PathVariable Long entryId, @RequestBody JournalEntry updatedEntry){
        journalEntries.put(entryId,updatedEntry);
        return true;
    }

    @DeleteMapping("/id/{entryId}")
    public boolean deleteEntryById(@PathVariable Long entryId){
        if(journalEntries.containsKey(entryId)){
            journalEntries.remove(entryId);
            return true;
        }

        return false;
    }

    @DeleteMapping
    public boolean deleteAllEntry(){
        journalEntries.clear();
        return true;
    }
}
