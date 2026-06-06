package com.example.newsletter.service;

import com.example.newsletter.entity.Subscriber;
import com.example.newsletter.repository.SubscriberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubscriberService {

    private final SubscriberRepository subscriberRepository;

    public SubscriberService(SubscriberRepository subscriberRepository) {
        this.subscriberRepository = subscriberRepository;
    }

    public List<Subscriber> getAllSubscribers() {
        return subscriberRepository.findAll();
    }

    public Subscriber saveSubscriber(Subscriber subscriber) {
        subscriber.setStatus("PENDING");
        return subscriberRepository.save(subscriber);
    }

    public Subscriber confirmSubscriber(Long id) {
        Optional<Subscriber> subscriber = subscriberRepository.findById(id);

        if (subscriber.isPresent()) {
            Subscriber s = subscriber.get();
            s.setStatus("CONFIRMED");
            return subscriberRepository.save(s);
        }

        return null;
    }

    public Subscriber unsubscribe(Long id) {
        Optional<Subscriber> subscriber = subscriberRepository.findById(id);

        if (subscriber.isPresent()) {
            Subscriber s = subscriber.get();
            s.setStatus("UNSUBSCRIBED");
            return subscriberRepository.save(s);
        }

        return null;
    }
}