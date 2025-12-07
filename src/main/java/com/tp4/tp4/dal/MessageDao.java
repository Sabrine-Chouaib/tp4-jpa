/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tp4.tp4.dal;

/**
 *
 * @author sabrine
 */

import com.tp4.tp4.Model.MessageDTO;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Repository;

@Repository
public class MessageDao {

    // Une file de messages par destinataire
    private final Map<String, LinkedBlockingQueue<MessageDTO>> queues = new ConcurrentHashMap<>();
    // Récupère la queue d'un destinataire (la crée si n'existe pas)
    private LinkedBlockingQueue<MessageDTO> getQueue(String receiver) {
        return queues.computeIfAbsent(receiver, k -> new LinkedBlockingQueue<>());
    }

    
    public void send(MessageDTO msg) {
        getQueue(msg.getTo()).offer(msg);
    }

  
    public MessageDTO receiveBlocking(String receiver) throws InterruptedException {
        return getQueue(receiver).take(); 
    }

   
    public MessageDTO receiveWithTimeout(String receiver, long timeoutMs) throws InterruptedException {
        return getQueue(receiver).poll(timeoutMs, TimeUnit.MILLISECONDS);
    }
}




