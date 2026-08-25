package com.project.PubSub.service;

import com.project.PubSub.model.Message;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Queue;

@Service
public class PublisherService {

    private int messageId = 0 ;

    public void publish(String topic, String data){

        messageId++ ;

        Message message = new Message(messageId, topic, data) ;

        for(Map.Entry<String, String> entry : PubSubStore.subscriptions.entrySet()){

            String subscriptionId = entry.getKey();
            String subscribedTopic = entry.getValue();

            if(subscribedTopic.equals(topic)){

                Queue<Message> queue = PubSubStore.queues.get(subscriptionId) ;
                queue.add(message) ;

            }
        }
    }
}
