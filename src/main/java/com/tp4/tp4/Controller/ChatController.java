/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp4.tp4.Controller;

/**
 *
 * @author sabrine
 */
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
    public MessageDTO receiveMessage(@PathVariable String receiver) throws InterruptedException {
        return chatService.receive(receiver);
    }

    
    @GetMapping("/receive-timeout/{receiver}")
    public MessageDTO receiveMessageTimeout(
            @PathVariable String receiver,
            @RequestParam long timeoutMs) throws InterruptedException {

        MessageDTO msg = chatService.receive(receiver, timeoutMs);
        return msg; 
    }
}



