package com.example.newsletter.controller;

import com.example.newsletter.entity.Subscriber;
import com.example.newsletter.service.SubscriberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscribers")
public class SubscriberController {

    private final SubscriberService subscriberService;

    public SubscriberController(SubscriberService subscriberService) {
        this.subscriberService = subscriberService;
    }

    @GetMapping
    public List<Subscriber> getAllSubscribers() {
        return subscriberService.getAllSubscribers();
    }

    @PostMapping
    public Subscriber saveSubscriber(@RequestBody Subscriber subscriber) {
        return subscriberService.saveSubscriber(subscriber);
    }

    @PostMapping("/{id}/confirm")
    public Subscriber confirmSubscriber(@PathVariable Long id) {
        return subscriberService.confirmSubscriber(id);
    }

    @PostMapping("/{id}/unsubscribe")
    public Subscriber unsubscribe(@PathVariable Long id) {
        return subscriberService.unsubscribe(id);
    }
}