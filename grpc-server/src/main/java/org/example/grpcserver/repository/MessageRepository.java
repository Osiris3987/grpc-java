package org.example.grpcserver.repository;

import org.example.grpcserver.domain.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Integer> {
    @Query(value = "SELECT * FROM message WHERE created_at > :date", nativeQuery = true)
    List<Message> findMessagesCreatedAfterDate(@Param("date") LocalDateTime date);
}
