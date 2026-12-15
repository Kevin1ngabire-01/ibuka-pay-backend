package com.auca.ibukapay.service;

import com.auca.ibukapay.model.Subscriber;
import com.auca.ibukapay.repository.BillerRepository;
import com.auca.ibukapay.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SubscriberService {

    @Autowired
    private SubscriberRepository subscriberRepository;

    @Autowired
    private BillerRepository billerRepository;

    public String saveSubscriber(Subscriber subscriber) {
        subscriberRepository.save(subscriber);
        return "Subscriber saved successfully";
    }

    public List<Subscriber> getAllSubscribers() {
        return subscriberRepository.findAll();
    }

    public Optional<Subscriber> getSubscriberById(UUID id) {
        return subscriberRepository.findById(id);
    }

    public String updateSubscriber(UUID id, Subscriber updated) {
        Optional<Subscriber> existing = subscriberRepository.findById(id);
        if (existing.isEmpty()) {
            return "The subscriber with that id does not exist";
        }
        Subscriber subscriber = existing.get();
        subscriber.setFirstName(updated.getFirstName());
        subscriber.setLastName(updated.getLastName());
        subscriber.setPhone(updated.getPhone());
        subscriber.setEmail(updated.getEmail());
        subscriberRepository.save(subscriber);
        return "Subscriber updated successfully";
    }

    public String deleteSubscriber(UUID id) {
        if (!subscriberRepository.existsById(id)) {
            return "The subscriber with that id does not exist";
        }
        subscriberRepository.deleteById(id);
        return "Subscriber deleted successfully";
    }

    // B1
    public List<Subscriber> getSubscribersByLastName(String lastName) {
        return subscriberRepository.findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }

    // C4: empty Optional when the biller does not exist
    public Optional<List<Subscriber>> getSubscribersOfBiller(UUID billerId) {
        if (!billerRepository.existsById(billerId)) {
            return Optional.empty();
        }
        return Optional.of(subscriberRepository.findSubscribersOfBiller(billerId));
    }
}
