package org.example.grpcserver.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MessageResponse {
    private Integer id;
    private String text;
    private LocalDateTime createdAt;
}
