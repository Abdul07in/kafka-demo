package com.majeed.chat.data.repository;

import com.majeed.chat.data.model.ChatRoom;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ChatRoomRepository {

    private final List<ChatRoom> chatRooms = new ArrayList<>();

    public ChatRoomRepository() {
        // Add some default chat rooms
        chatRooms.add(new ChatRoom("general", "General"));
        chatRooms.add(new ChatRoom("tech", "Technology"));
        chatRooms.add(new ChatRoom("random", "Random"));
    }

    public List<ChatRoom> findAll() {
        return chatRooms;
    }

    public Optional<ChatRoom> findByRoomId(String roomId) {
        return chatRooms.stream()
                .filter(room -> room.getRoomId().equals(roomId))
                .findFirst();
    }

    public ChatRoom save(ChatRoom chatRoom) {
        chatRooms.add(chatRoom);
        return chatRoom;
    }
}
