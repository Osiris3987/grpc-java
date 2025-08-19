package org.example.grpcserver.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageRequest {
    private String text;
    private LocalDateTime createdAt;
}
