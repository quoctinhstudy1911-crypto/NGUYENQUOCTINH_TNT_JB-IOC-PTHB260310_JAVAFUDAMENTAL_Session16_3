package com.stu.exercise3.presentation;
import com.stu.exercise3.service.MessageService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        MessageService messageService = new MessageService();
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("\n--- Chat Application ---");
            System.out.println("1. Send Message");
            System.out.println("2. Show Chat History");
            System.out.println("3. Filter Messages By Sender");
            System.out.println("4. Filter Messages By Date");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: {
                    System.out.print("Enter sender name: ");
                    String sender = scanner.nextLine();

                    if (sender.trim().isEmpty()) {
                        System.out.println("Sender can not be empty");
                        break;
                    }

                    System.out.print("Enter message content: ");
                    String content = scanner.nextLine();

                    if (content.trim().isEmpty()) {
                        System.out.println("Content can not be empty");
                        break;
                    }

                    messageService.sendMessage(sender, content);
                    System.out.println("Message sent successfully");
                    break;
                }

                case 2: {
                    messageService.showHistory();
                    break;
                }

                case 3: {
                    System.out.print("Enter sender name: ");
                    String sender = scanner.nextLine();
                    messageService.filterBySender(sender);
                    break;
                }

                case 4: {
                    try {
                        System.out.print("Enter date (dd-MM-yyyy): ");
                        String inputDate = scanner.nextLine();
                        LocalDate date = LocalDate.parse(inputDate, formatter);
                        messageService.filterByDate(date);
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format");
                    }
                    break;
                }

                case 0: {
                    System.out.println("Program exited");
                    System.exit(0);
                    break;
                }

                default: {
                    System.out.println("Invalid choice");
                }
            }
        }
    }
}