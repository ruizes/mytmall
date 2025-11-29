package com.warframe.mytmall.dao;

import com.warframe.mytmall.pojo.Message;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MessageDAO extends BaseDAO {
    Message get(Integer id);
    
    List<Message> list(@Param("senderId") Integer senderId, @Param("receiverId") Integer receiverId);
    
    int add(Message message);
    
    int update(Message message);
    
    int delete(Integer id);
    
    List<Message> listByUser(Integer userId);
}