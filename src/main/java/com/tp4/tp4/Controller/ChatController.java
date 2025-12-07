package com.tp4.tp4.Controller;

import com.tp4.tp4.Model.MessageDTO;
import com.tp4.tp4.Service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/send")
    public void sendMessage(@RequestBody MessageDTO message) {
        chatService.send(message);
    }

    @PostMapping("/receive/{receiver}")
    public MessageDTO receiveMessage(@PathVariable String receiver) {
        return chatService.receive(receiver);
    }
}
