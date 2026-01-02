package com.substring.chat.controllers;

import com.substring.chat.entities.AccessChat;
import com.substring.chat.playload.AccessRequest;
import com.substring.chat.playload.AccessResponse;
import com.substring.chat.repositories.AccessChatRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app")
@RequiredArgsConstructor
public class AccessChatController {

    private final AccessChatRepository accessChatRepository;
    private final ModelMapper modelMapper;

    @PostMapping("/access-chat")
    @Transactional
    public ResponseEntity<AccessResponse> accessChat(
            @RequestBody AccessRequest accessRequest
    ) {

        System.out.println("✅ ACCESS CHAT API HIT");
        System.out.println("Sender: " + accessRequest.getSenderId());
        System.out.println("Receiver: " + accessRequest.getReceiverId());


        AccessChat saved = accessChatRepository.save(
                AccessChat.builder()
                        .senderId(accessRequest.getSenderId())
                        .receiverId(accessRequest.getReceiverId())
                        .build()
        );

        return ResponseEntity.ok(
                modelMapper.map(saved, AccessResponse.class)
        );
    }

    @GetMapping("/getAccessChat")
    public ResponseEntity<List<AccessResponse>> getAccessChat() {
        return ResponseEntity.ok(
                accessChatRepository.findAll()
                        .stream()
                        .map(a -> modelMapper.map(a, AccessResponse.class))
                        .toList()
        );
    }
}

