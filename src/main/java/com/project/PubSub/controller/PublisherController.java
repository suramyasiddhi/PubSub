package com.project.PubSub.controller;

import com.project.PubSub.dto.PublishRequest;
import com.project.PubSub.service.PublisherService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/publisher")
public class PublisherController {

    private final PublisherService publisherService ;

    public PublisherController(PublisherService publisherService){
        this.publisherService = publisherService ;
    }

    @PostMapping("/publish")
    public void publish(@RequestBody PublishRequest request){
        publisherService.publish(request.getTopic(), request.getData());
    }

}
