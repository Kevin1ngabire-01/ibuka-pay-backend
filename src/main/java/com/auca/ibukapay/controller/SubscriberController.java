package com.auca.ibukapay.controller;

import com.auca.ibukapay.model.Subscriber;
import com.auca.ibukapay.service.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/subscribers")
public class SubscriberController {

    @Autowired
    private SubscriberService subscriberService;

    @PostMapping("/save")
    public ResponseEntity<String> saveSubscriber(@RequestBody Subscriber subscriber) {
        String message = subscriberService.saveSubscriber(subscriber);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Subscriber>> getAllSubscribers() {
        return new ResponseEntity<>(subscriberService.getAllSubscribers(), HttpStatus.OK);
    }

    // B1
    @GetMapping("/by-last-name")
    public ResponseEntity<List<Subscriber>> getSubscribersByLastName(@RequestParam String lastName) {
        return new ResponseEntity<>(subscriberService.getSubscribersByLastName(lastName), HttpStatus.OK);
    }

    // C4
    @GetMapping("/of-biller/{billerId}")
    public ResponseEntity<?> getSubscribersOfBiller(@PathVariable UUID billerId) {
        Optional<List<Subscriber>> subscribers = subscriberService.getSubscribersOfBiller(billerId);
        if (subscribers.isPresent()) {
            return new ResponseEntity<>(subscribers.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The biller with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSubscriberById(@PathVariable UUID id) {
        Optional<Subscriber> subscriber = subscriberService.getSubscriberById(id);
        if (subscriber.isPresent()) {
            return new ResponseEntity<>(subscriber.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("The subscriber with that id does not exist", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateSubscriber(@PathVariable UUID id, @RequestBody Subscriber subscriber) {
        String message = subscriberService.updateSubscriber(id, subscriber);
        if (message.equals("Subscriber updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSubscriber(@PathVariable UUID id) {
        String message = subscriberService.deleteSubscriber(id);
        if (message.equals("Subscriber deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }
}
