package com.project.PubSub.controller;

import com.project.PubSub.dto.SubscribeRequest;
import com.project.PubSub.model.Message;
import com.project.PubSub.service.SubscriberService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscriber")
public class SubscriberController {

    private final SubscriberService subscriberService ;

    public SubscriberController(SubscriberService subscriberService){
        this.subscriberService = subscriberService ;
    }

    @PostMapping("/subscribe")
    public void subscribe(@RequestBody SubscribeRequest request){
        subscriberService.subscribe(request.getSubscriptionId(), request.getTopic());
    }

    @GetMapping("/get/{subscriptionId}")
    public Message getMessage(@PathVariable String subscriptionId){
        return subscriberService.getMessage(subscriptionId) ;
    }

    @PostMapping("/ack/{subscriptionId}")
    public void ack(@PathVariable String subscriptionId){
        subscriberService.acknowledge(subscriptionId);
    }
}
