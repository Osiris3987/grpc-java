package org.example.grpcserver.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.grpcserver.domain.entity.Message;
import org.example.grpcserver.repository.MessageRepository;
import org.example.grpcserver.service.MessageService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {
    private final MessageRepository messageRepository;

    @Override
    public Message create(Message message) {
        return messageRepository.save(message);
    }

    @Override
    public Message getById(Integer id) {
        return messageRepository.findById(id).orElse(null);
    }

    @Override
    public List<Message> getMessagesAfterDate(LocalDateTime localDateTime) {
        return messageRepository.findMessagesCreatedAfterDate(localDateTime);
    }
}
