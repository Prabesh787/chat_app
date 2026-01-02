package com.substring.chat.playload;


import lombok.*;


@RequiredArgsConstructor
@Setter
@Getter
public class AccessResponse {

    private Long id;
    private String receiverId;
    private String senderId;
}
