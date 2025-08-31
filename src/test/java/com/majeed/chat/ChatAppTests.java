package com.majeed.chat;

import com.majeed.chat.data.model.ChatRoom;
import com.majeed.chat.service.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.hasSize;
import com.majeed.chat.ChatApplication;


import org.springframework.test.context.TestPropertySource;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = ChatApplication.class)
@AutoConfigureMockMvc
@TestPropertySource(properties = { "spring.kafka.bootstrap-servers=localhost:9092" })
class ChatAppTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private KafkaProducerService kafkaProducerService;

    @Test
    void testGetChatRooms() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/api/chat-rooms"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3))); // 3 default rooms
    }

    @Test
    void testCreateChatRoom() throws Exception {
        ChatRoom newRoom = new ChatRoom("new-room", "New Room");
        String newRoomJson = "{\"roomId\":\"new-room\",\"roomName\":\"New Room\"}";

        mockMvc.perform(MockMvcRequestBuilders.post("/api/chat-rooms")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(newRoomJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.roomId").value("new-room"))
                .andExpect(jsonPath("$.roomName").value("New Room"));

        mockMvc.perform(MockMvcRequestBuilders.get("/api/chat-rooms"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)));
    }
}
