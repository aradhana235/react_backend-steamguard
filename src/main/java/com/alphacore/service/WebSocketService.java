package com.alphacore.service;

import com.alphacore.dto.DeviceStatusMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class WebSocketService {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketService(
            SimpMessagingTemplate messagingTemplate) {

        this.messagingTemplate = messagingTemplate;
    }

    public void sendDeviceStatus(
            DeviceStatusMessage message) {

        messagingTemplate.convertAndSend(
                "/topic/device-status",
                message
        );
    }
}