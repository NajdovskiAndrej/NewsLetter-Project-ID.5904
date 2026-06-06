package com.example.newsletter.service;

import com.example.newsletter.entity.MailingList;
import com.example.newsletter.repository.MailingListRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MailingListService {

    private final MailingListRepository mailingListRepository;

    public MailingListService(MailingListRepository mailingListRepository) {
        this.mailingListRepository = mailingListRepository;
    }

    public List<MailingList> getAllLists() {
        return mailingListRepository.findAll();
    }

    public MailingList saveList(MailingList list) {
        return mailingListRepository.save(list);
    }
}