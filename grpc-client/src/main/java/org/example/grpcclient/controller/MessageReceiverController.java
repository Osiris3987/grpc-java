package org.example.grpcclient.controller;

import lombok.RequiredArgsConstructor;
import org.example.grpcclient.model.GetMessagesAfterDateRequest;
import org.example.grpcclient.service.MessageReceiverService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageReceiverController {
    private final MessageReceiverService messageReceiverService;

    @GetMapping("/{id}")
    public void getMessage(@PathVariable Integer id) {
        messageReceiverService.receiveMessageById(id);
    }

    @GetMapping
    public void getMessagesAfterDate(@RequestBody GetMessagesAfterDateRequest request) {
        messageReceiverService.receiveMessageAfterDate(request.getDate());
    }
}
