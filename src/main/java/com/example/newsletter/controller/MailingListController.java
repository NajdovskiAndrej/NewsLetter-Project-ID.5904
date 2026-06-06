package com.example.newsletter.controller;

import com.example.newsletter.entity.MailingList;
import com.example.newsletter.service.MailingListService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lists")
public class MailingListController {

    private final MailingListService mailingListService;

    public MailingListController(MailingListService mailingListService) {
        this.mailingListService = mailingListService;
    }

    @GetMapping
    public List<MailingList> getAllLists() {
        return mailingListService.getAllLists();
    }

    @PostMapping
    public MailingList createList(@RequestBody MailingList list) {
        return mailingListService.saveList(list);
    }
}