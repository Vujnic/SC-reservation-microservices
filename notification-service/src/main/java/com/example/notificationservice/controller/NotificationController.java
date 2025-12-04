package com.example.notificationservice.controller;

import com.example.notificationservice.dto.NotificationRequest;
import com.example.notificationservice.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    @Autowired
    private MailService mailService;

    @PostMapping("/reservation")
    public String handleReservationNotification(@RequestBody NotificationRequest request) {

        String email = request.getUser().getEmail();
        String subject = "Nova rezervacija #" + request.getReservation().getId();
        String body = "Pozdrav " + request.getUser().getFirstName() + ",\n\n"
                + "Vaša rezervacija je kreirana.\n"
                + "Status: " + request.getReservation().getStatus();

        mailService.sendMail(email, subject, body);

        System.out.println("Email poslat na: " + email);

        return "OK";
    }
}