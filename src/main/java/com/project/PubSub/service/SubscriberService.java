package com.project.PubSub.service;

import com.project.PubSub.model.Message;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Queue;

@Service
public class SubscriberService {

    public void subscribe(String subscriptionId, String topic){
        PubSubStore.subscriptions.put(subscriptionId, topic) ;
        PubSubStore.queues.put(subscriptionId, new LinkedList<>()) ;
    }

    public Message getMessage(String subscriptionId){
        Queue<Message> queue = PubSubStore.queues.get(subscriptionId) ;
        Message message = queue.poll() ;
        PubSubStore.inFlight.put(subscriptionId, message) ;
        return message ;
    }

    public void acknowledge(String subscriptionId) {
        PubSubStore.inFlight.remove(subscriptionId);
    }

}
