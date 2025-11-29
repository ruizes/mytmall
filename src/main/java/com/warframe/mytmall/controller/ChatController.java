package com.warframe.mytmall.controller;

import com.warframe.mytmall.pojo.Message;
import com.warframe.mytmall.pojo.OfflineMessage;
import com.warframe.mytmall.service.MessageService;
import com.warframe.mytmall.service.OfflineMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/chat")
public class ChatController {
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private OfflineMessageService offlineMessageService;

    @RequestMapping(value = "/send", method = RequestMethod.POST)
    @ResponseBody
    public String sendMessage(Integer senderId, Integer receiverId, String content) {
        try {
            Message message = new Message();
            message.setSenderId(senderId);
            message.setReceiverId(receiverId);
            message.setContent(content);
            message.setSendTime(new Date());
            message.setIsRead(0);
            
            messageService.add(message);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    @RequestMapping(value = "/getHistory", method = RequestMethod.GET)
    @ResponseBody
    public List<Message> getMessageHistory(Integer senderId, Integer receiverId) {
        try {
            return messageService.list(senderId, receiverId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @RequestMapping(value = "/getOffline", method = RequestMethod.GET)
    @ResponseBody
    public List<OfflineMessage> getOfflineMessages(Integer userId) {
        try {
            return offlineMessageService.listByUser(userId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @RequestMapping(value = "/sendOffline", method = RequestMethod.POST)
    @ResponseBody
    public String sendOfflineMessage(Integer senderId, Integer receiverId, String content) {
        try {
            OfflineMessage offlineMessage = new OfflineMessage();
            offlineMessage.setSenderId(senderId);
            offlineMessage.setReceiverId(receiverId);
            offlineMessage.setContent(content);
            offlineMessage.setSendTime(new Date());
            offlineMessage.setIsRead(0);
            
            offlineMessageService.add(offlineMessage);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    @RequestMapping(value = "/markRead", method = RequestMethod.POST)
    @ResponseBody
    public String markMessagesAsRead(Integer senderId, Integer receiverId) {
        try {
            // Mark messages as read
            List<Message> messages = messageService.list(senderId, receiverId);
            for (Message message : messages) {
                if (message.getIsRead() == 0 && message.getReceiverId() == receiverId) {
                    message.setIsRead(1);
                    messageService.update(message);
                }
            }
            
            // Mark offline messages as read
            List<OfflineMessage> offlineMessages = offlineMessageService.list(senderId, receiverId);
            for (OfflineMessage offlineMessage : offlineMessages) {
                if (offlineMessage.getIsRead() == 0 && offlineMessage.getReceiverId() == receiverId) {
                    offlineMessage.setIsRead(1);
                    offlineMessageService.update(offlineMessage);
                }
            }
            
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
}