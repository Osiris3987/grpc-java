package org.example.grpcserver.service;

import org.example.grpcserver.domain.entity.Message;

import java.time.LocalDateTime;
import java.util.List;

public interface MessageService {
    Message create(Message message);
    Message getById(Integer id);
    List<Message> getMessagesAfterDate(LocalDateTime localDateTime);
}
