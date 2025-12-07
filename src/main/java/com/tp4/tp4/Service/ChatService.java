package com.tp4.tp4.Service;

import com.tp4.tp4.Model.Message;
import com.tp4.tp4.Model.User;
import com.tp4.tp4.Model.MessageDTO;
import com.tp4.tp4.Repository.MessageRepository;
import com.tp4.tp4.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public ChatService(MessageRepository messageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    public void send(MessageDTO msg) {
        User sender = userRepository.findByUsername(msg.getAuthor());
        User receiver = userRepository.findByUsername(msg.getTo());

        // Créer les utilisateurs s'ils n'existent pas
        if (sender == null) {
            sender = userRepository.save(new User(msg.getAuthor()));
        }
        if (receiver == null) {
            receiver = userRepository.save(new User(msg.getTo()));
        }

        Message message = new Message(sender, receiver, msg.getContent());
        messageRepository.save(message);
    }

    public MessageDTO receive(String receiverUsername) {
        User receiver = userRepository.findByUsername(receiverUsername);
        if (receiver == null) return null;

        List<Message> messages = messageRepository.findByReceiverOrderByTimestampAsc(receiver);
        if (messages.isEmpty()) return null;

        Message message = messages.get(0);
        // Optionnel : supprimer le message après lecture
        messageRepository.delete(message);

        return new MessageDTO(
                message.getSender().getUsername(),
                message.getReceiver().getUsername(),
                message.getContent()
        );
    }
}
