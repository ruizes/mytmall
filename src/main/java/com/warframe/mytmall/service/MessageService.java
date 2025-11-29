package com.warframe.mytmall.service;

import com.warframe.mytmall.pojo.Message;

import java.util.List;

public interface MessageService {
    Message get(Integer id);
    
    List<Message> list(Integer senderId, Integer receiverId);
    
    int add(Message message);
    
    int update(Message message);
    
    int delete(Integer id);
    
    List<Message> listByUser(Integer userId);
}