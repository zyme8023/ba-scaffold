package com.wt.scaffold.config.socket;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

@Slf4j
public class SocketSend {

    public static void send(WebSocketSession session,Object str){
        try {
            synchronized (session) {
                TextMessage textMessage = new TextMessage(str.toString());
                session.sendMessage(textMessage);
            }
        } catch (Exception e) {
            log.error("socket消息发送失败 {}",e.getMessage());
        }
    }

}
