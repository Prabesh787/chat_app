package com.substring.chat.repositories;

import com.substring.chat.entities.AccessChat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessChatRepository extends JpaRepository<AccessChat, Long> {

}
