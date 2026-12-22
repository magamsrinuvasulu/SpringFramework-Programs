package com.srinu.SpringRunners;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import java.time.*;
@Order(1)
@Component
public class EmailNotificationRunner implements CommandLineRunner {
    @Value("${email.recipientEmail}")
    private String recipientEmail;
    @Value("${email.senderEmail}")
    private String senderEmail;
    @Value("${email.subject}")
    private String subject;
    @Value("${email.message}")
    private String message;
    @Value("${spring.application.name}")
    private String applicationName;
    @Value("${email.notificationEnabled}")
    private boolean notificationEnabled;
    @Value("#{T(java.time.LocalDateTime).now()}")
    private LocalDateTime sentTime;
    @Override
    public void run(String... args) {
        System.out.println("****** Email Notification Runner Started ******");
        System.out.println("Recipient Email: " + recipientEmail);
        System.out.println("Sender Email: " + senderEmail);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Notification Enabled: " + notificationEnabled);
        System.out.println("Sent Time: " + sentTime);
    }
	public void runAnother() {
        System.out.println("This is not part of Spring Boot Runner Methods");
    }
}