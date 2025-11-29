package com.warframe.mytmall.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.warframe.mytmall.pojo.Message;
import com.warframe.mytmall.service.MessageService;
import com.warframe.mytmall.service.OfflineMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint("/chatWebSocket/{userId}")
@Component
public class ChatWebSocket {
    // Static variable to record the number of currently online connections
    private static int onlineCount = 0;
    
    // A thread-safe Set to store all ChatWebSocket object instances for concurrent use
    private static CopyOnWriteArraySet<ChatWebSocket> webSocketSet = new CopyOnWriteArraySet<ChatWebSocket>();
    
    // Session with a client connection, needed to send data to the client
    private Session session;
    
    // User ID associated with the current WebSocket connection
    private String userId;
    
    // Autowired services
    private static MessageService messageService;
    private static OfflineMessageService offlineMessageService;
    private static ObjectMapper objectMapper;

    @Autowired
    public void setMessageService(MessageService messageService) {
        ChatWebSocket.messageService = messageService;
    }

    @Autowired
    public void setOfflineMessageService(OfflineMessageService offlineMessageService) {
        ChatWebSocket.offlineMessageService = offlineMessageService;
    }

    @Autowired
    public void setObjectMapper(ObjectMapper objectMapper) {
        ChatWebSocket.objectMapper = objectMapper;
    }

    /**
     * Connection established call
     */
    @OnOpen
    public void onOpen(Session session, @PathParam("userId") String userId) {
        this.session = session;
        this.userId = userId;
        webSocketSet.add(this);
        addOnlineCount();
        System.out.println("User " + userId + " connected, current online count: " + getOnlineCount());
        
        // Send offline messages to the user when they connect
        try {
            sendOfflineMessages(userId);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Connection closed call
     */
    @OnClose
    public void onClose() {
        webSocketSet.remove(this);
        subOnlineCount();
        System.out.println("User " + userId + " disconnected, current online count: " + getOnlineCount());
    }

    /**
     * Message received call
     */
    @OnMessage
    public void onMessage(String message, Session session) {
        System.out.println("Received message from user " + userId + ": " + message);
        
        try {
            // Parse message
            Map<String, Object> messageMap = objectMapper.readValue(message, Map.class);
            Integer senderId = Integer.valueOf(userId);
            Integer receiverId = Integer.valueOf(messageMap.get("receiverId").toString());
            String content = messageMap.get("content").toString();
            
            // Save message to database
            Message chatMessage = new Message();
            chatMessage.setSenderId(senderId);
            chatMessage.setReceiverId(receiverId);
            chatMessage.setContent(content);
            chatMessage.setSendTime(new Date());
            chatMessage.setIsRead(0);
            messageService.add(chatMessage);
            
            // Try to send message to receiver
            boolean isSent = sendMessageToUser(receiverId.toString(), message);
            
            // If receiver is offline, save to offline messages
            if (!isSent) {
                com.warframe.mytmall.pojo.OfflineMessage offlineMessage = new com.warframe.mytmall.pojo.OfflineMessage();
                offlineMessage.setSenderId(senderId);
                offlineMessage.setReceiverId(receiverId);
                offlineMessage.setContent(content);
                offlineMessage.setSendTime(new Date());
                offlineMessage.setIsRead(0);
                offlineMessageService.add(offlineMessage);
                
                // Notify sender that message was sent as offline
                Map<String, Object> notificationMap = new HashMap<>();
                notificationMap.put("type", "offline_notification");
                notificationMap.put("receiverId", receiverId);
                String offlineNotification = objectMapper.writeValueAsString(notificationMap);
                this.sendMessage(offlineNotification);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Error occurred call
     */
    @OnError
    public void onError(Session session, Throwable error) {
        System.out.println("Error occurred in WebSocket connection for user " + userId);
        error.printStackTrace();
    }

    /**
     * Send message to a specific user
     */
    public boolean sendMessageToUser(String userId, String message) {
        for (ChatWebSocket item : webSocketSet) {
            if (item.userId.equals(userId)) {
                try {
                    item.sendMessage(message);
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        }
        return false;
    }

    /**
     * Send message to all users
     */
    public static void sendMessageToAll(String message) throws IOException {
        for (ChatWebSocket item : webSocketSet) {
            item.sendMessage(message);
        }
    }

    /**
     * Send offline messages to a user
     */
    private void sendOfflineMessages(String userId) throws IOException {
        try {
            List<com.warframe.mytmall.pojo.OfflineMessage> offlineMessages = offlineMessageService.listByUser(Integer.valueOf(userId));
            if (offlineMessages != null && !offlineMessages.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("type", "offline_messages");
                response.put("messages", offlineMessages);
                String json = objectMapper.writeValueAsString(response);
                this.sendMessage(json);
                
                // Mark offline messages as read
                for (com.warframe.mytmall.pojo.OfflineMessage offlineMessage : offlineMessages) {
                    offlineMessage.setIsRead(1);
                    offlineMessageService.update(offlineMessage);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Send message through Session
     */
    private void sendMessage(String message) throws IOException {
        this.session.getBasicRemote().sendText(message);
    }

    public static synchronized int getOnlineCount() {
        return onlineCount;
    }

    public static synchronized void addOnlineCount() {
        ChatWebSocket.onlineCount++;
    }

    public static synchronized void subOnlineCount() {
        ChatWebSocket.onlineCount--;
    }
}