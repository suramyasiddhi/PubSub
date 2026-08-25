package com.project.PubSub.service;

import com.project.PubSub.model.Message;

import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class PubSubStore {

    public static Map<String, String> subscriptions = new HashMap<>() ; // id -> topic

    public static Map<String, Queue<Message>> queues = new HashMap<>() ; // id -> queue

    public static Map<String, Message> inFlight = new HashMap<>() ; // subscriptionId -> message being processed
}
