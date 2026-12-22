package com.srinu.SpringRunners;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.core.annotation.Order;
import java.time.LocalDateTime;
@Order(3)
@Component
public class PushMessage implements CommandLineRunner {
    @Value("${push.deviceId}")
    private String deviceId;
    @Value("${push.title}")
    private String title;
    @Value("${push.message}")
    private String message;
    @Value("${push.applicationName}")
    private String applicationName;
    @Value("${push.notificationEnabled}")
    private boolean notificationEnabled;
    @Value("#{T(java.time.LocalDateTime).now()}")
    private LocalDateTime sentTime;
    @Override
    public void run(String... args) {
        System.out.println("****** Push Message Notification Started ******");
        System.out.println("Device ID: " + deviceId);
        System.out.println("Title: " + title);
        System.out.println("Message: " + message);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Notification Enabled: " + notificationEnabled);
        System.out.println("Sent Time: " + sentTime);
    }
    public void runAnother() {
        System.out.println("This is not part of Spring Boot Runner Methods");
    }
}
