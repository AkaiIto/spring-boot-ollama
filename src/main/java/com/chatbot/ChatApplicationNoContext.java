package com.chatbot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ChatApplicationNoContext implements CommandLineRunner {

    private final ChatClient chatClient;

    public ChatApplicationNoContext(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public static void main(String[] args) {
        SpringApplication.run(ChatApplicationNoContext.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Chatbot ready! Type 'exit' to quit ===\n");

        while (true) {
            System.out.print("You: ");
            System.out.flush();
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (input.isEmpty()) continue;

            System.out.print("Bot: ");
            System.out.flush();

            // Use non-streaming, same as REST controller
            String response = chatClient.prompt()
                    .user(input)
                    .call()
                    .content();

            System.out.println(response + "\n");
        }

        scanner.close();
    }
}