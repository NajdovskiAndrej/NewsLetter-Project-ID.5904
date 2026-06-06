package com.example.newsletter.repository;

import com.example.newsletter.entity.MailingList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MailingListRepository extends JpaRepository<MailingList, Long> {
}