package com.substring.chat.entities;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="access_chat")
@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class AccessChat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="sender_id", nullable=false)
    private String senderId;

    @Column(name="receiver_id", nullable=false)
    private String receiverId;


}
