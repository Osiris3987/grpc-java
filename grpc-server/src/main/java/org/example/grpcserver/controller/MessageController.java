package org.example.grpcserver.controller;

import lombok.RequiredArgsConstructor;
import org.example.grpcserver.domain.entity.Message;
import org.example.grpcserver.model.MessageRequest;
import org.example.grpcserver.model.MessageResponse;
import org.example.grpcserver.service.MessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @PostMapping
    public MessageResponse createMessage(@RequestBody MessageRequest messageRequest) {
        Message message = messageService.create(new Message(messageRequest.getText(), LocalDateTime.now()));
        return MessageResponse.builder()
                .id(message.getId())
                .text(message.getText())
                .createdAt(message.getCreatedAt())
                .build();
    }
}
