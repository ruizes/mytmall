package com.warframe.mytmall.service.impl;

import com.warframe.mytmall.dao.OfflineMessageDAO;
import com.warframe.mytmall.pojo.OfflineMessage;
import com.warframe.mytmall.service.OfflineMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfflineMessageServiceImpl implements OfflineMessageService {
    @Autowired
    private OfflineMessageDAO offlineMessageDAO;

    @Override
    public OfflineMessage get(Integer id) {
        return offlineMessageDAO.get(id);
    }

    @Override
    public List<OfflineMessage> list(Integer senderId, Integer receiverId) {
        return offlineMessageDAO.list(senderId, receiverId);
    }

    @Override
    public int add(OfflineMessage offlineMessage) {
        return offlineMessageDAO.add(offlineMessage);
    }

    @Override
    public int update(OfflineMessage offlineMessage) {
        return offlineMessageDAO.update(offlineMessage);
    }

    @Override
    public int delete(Integer id) {
        return offlineMessageDAO.delete(id);
    }

    @Override
    public List<OfflineMessage> listByUser(Integer userId) {
        return offlineMessageDAO.listByUser(userId);
    }
}