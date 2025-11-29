package com.warframe.mytmall.service.impl;

import com.warframe.mytmall.dao.MessageDAO;
import com.warframe.mytmall.pojo.Message;
import com.warframe.mytmall.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {
    @Autowired
    private MessageDAO messageDAO;

    @Override
    public Message get(Integer id) {
        return messageDAO.get(id);
    }

    @Override
    public List<Message> list(Integer senderId, Integer receiverId) {
        return messageDAO.list(senderId, receiverId);
    }

    @Override
    public int add(Message message) {
        return messageDAO.add(message);
    }

    @Override
    public int update(Message message) {
        return messageDAO.update(message);
    }

    @Override
    public int delete(Integer id) {
        return messageDAO.delete(id);
    }

    @Override
    public List<Message> listByUser(Integer userId) {
        return messageDAO.listByUser(userId);
    }
}