package com.warframe.mytmall.dao;

import com.warframe.mytmall.pojo.OfflineMessage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OfflineMessageDAO extends BaseDAO {
    OfflineMessage get(Integer id);
    
    List<OfflineMessage> list(@Param("senderId") Integer senderId, @Param("receiverId") Integer receiverId);
    
    int add(OfflineMessage offlineMessage);
    
    int update(OfflineMessage offlineMessage);
    
    int delete(Integer id);
    
    List<OfflineMessage> listByUser(Integer userId);
}