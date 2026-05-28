package com.stu.exercise3.service;
import com.stu.exercise3.entity.Message;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MessageService {

    private final List<Message> messages = new ArrayList<>();

    public void sendMessage(String sender, String content) {
        Message message = new Message(sender, content, LocalDateTime.now());
        messages.add(message);
    }

    public void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("No messages found");
            return;
        }
        System.out.println("Chat History:");
        messages.forEach(System.out::println);
    }

    public void filterBySender(String sender) {
        List<Message> filterMessages = messages.stream()
                .filter(message -> message.getSender().equalsIgnoreCase(sender))
                .toList();

        if (filterMessages.isEmpty()) {
            System.out.println("No messages found");
            return;
        }
        System.out.println("Messages from " + sender + ":");
        filterMessages.forEach(System.out::println);
    }

    public void filterByDate(LocalDate date) {
        List<Message> filterMessages = messages.stream()
                .filter(message -> message.getTimestamp().toLocalDate().equals(date))
                .toList();

        if (filterMessages.isEmpty()) {
            System.out.println("No messages found");
            return;
        }
        System.out.println("Messages on " + date + ":");
        filterMessages.forEach(System.out::println);
    }
}