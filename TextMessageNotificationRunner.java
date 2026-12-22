package com.srinu.SpringRunners;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.core.annotation.Order;
import org.springframework.beans.factory.annotation.Value;
import java.time.*;
@Order(2)
@Component
public class TextMessageNotification implements ApplicationRunner {
    @Value("${sms.phoneNumber}")
    private String phoneNumber;
    @Value("${sms.senderName}")
    private String senderName;
    @Value("${sms.message}")
    private String message;
    @Value("${sms.applicationName}")
    private String applicationName;
    @Value("${sms.notificationEnabled}")
    private boolean notificationEnabled;
    @Value("#{T(java.time.LocalDateTime).now()}")
    private LocalDateTime sentTime;
    @Override
    public void run(ApplicationArguments args) {
        System.out.println("****** Text Message Notification Runner Started ******");
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Sender Name: " + senderName);
        System.out.println("Message: " + message);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Notification Enabled: " + notificationEnabled);
        System.out.println("Sent Time: " + sentTime);
    }
    public void runAnother() {
        System.out.println("This is not part of Spring Boot Runner Methods");
    }
}