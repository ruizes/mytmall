package com.warframe.mytmall.service;

import com.warframe.mytmall.pojo.OfflineMessage;

import java.util.List;

public interface OfflineMessageService {
    OfflineMessage get(Integer id);
    
    List<OfflineMessage> list(Integer senderId, Integer receiverId);
    
    int add(OfflineMessage offlineMessage);
    
    int update(OfflineMessage offlineMessage);
    
    int delete(Integer id);
    
    List<OfflineMessage> listByUser(Integer userId);
}