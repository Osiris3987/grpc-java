package org.example.grpcclient.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GetMessagesAfterDateRequest {
    private LocalDateTime date;
}
