/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp4.tp4.Service;

/**
 *
 * @author sabrine
 */
import com.tp4.tp4.dal.MessageDao;
import com.tp4.tp4.Model.MessageDTO;


import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final MessageDao messageDao;

    public ChatService(MessageDao messageDao) {
        this.messageDao = messageDao;
    }


    public void send(MessageDTO msg) {
        messageDao.send(msg);
    }

    
    public MessageDTO receive(String receiver) throws InterruptedException {
        return messageDao.receiveBlocking(receiver);
    }

   
    public MessageDTO receive(String receiver, long timeoutMs) throws InterruptedException {
        return messageDao.receiveWithTimeout(receiver, timeoutMs);
    }
}




