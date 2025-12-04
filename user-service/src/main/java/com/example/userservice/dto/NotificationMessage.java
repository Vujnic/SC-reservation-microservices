package com.example.userservice.dto;

import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationMessage implements Serializable {

    public enum Type {
        ACTIVATION_EMAIL
    }

    private Type type;
    private String toEmail;
    private String subject;
    private String content;
}