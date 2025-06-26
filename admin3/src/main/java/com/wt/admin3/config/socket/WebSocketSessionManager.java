package com.wt.admin3.config.socket;


import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wt.admin3.domain.vo.UserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class WebSocketSessionManager {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 保存连接 session 的地方
     */
    private static final Map<Object, WebSocketSession> SESSION_POOL = new ConcurrentHashMap<>();

    /**
     * 添加 session
     * @param key
     */
    public static void add(Object key, WebSocketSession session) {
        // 添加 session
        SESSION_POOL.put(key, session);
    }

    /**
     * 删除 session,会返回删除的 session
     * @param token
     * @return
     */
    public static WebSocketSession remove(Object token) {
        // 删除 session
        return SESSION_POOL.remove(token);
    }

    /**
     * 获得 session
     * @param token
     * @return
     */
    public static WebSocketSession get(Object token) {
        return SESSION_POOL.get(token);
    }

    public static void sendToUser(Object token,Object json) {
        WebSocketSession webSocketSession = get(token);
        sendToUser(webSocketSession, json, token);
    }

    public static void sendToUser(String token,Object json) {
        WebSocketSession webSocketSession = get(token);
        sendToUser(webSocketSession, json, token);
    }

    public static void sendToTenant(String token,Object json) {
        Set<Object> set = SESSION_POOL.keySet();
        Iterator<Object> iterator = set.iterator();
        while (iterator.hasNext()){
            Object key = iterator.next();
            WebSocketSession webSocketSession = get(key);
            if(!webSocketSession.isOpen()){
                continue;
            }
            if(key instanceof UserVO){
                Integer tenantId = ((UserVO) key).getTenantId();
                if(tenantId.toString().equals(token)){
                    sendToUser(webSocketSession,json);
                }
            }
            // User:tenantId:业务:时间戳
            if(key instanceof String){
                if(key.toString().contains(token)){
                    sendToUser(webSocketSession,json);
                }
            }
        }
    }

    public static void sendToAll(Object json) {
        Set<Object> set =  SESSION_POOL.keySet();
        Iterator<Object> iterator = set.iterator();
        while (iterator.hasNext()){
            Object key = iterator.next();
            sendToUser(key,json);
        }
    }

    private static void sendToUser(WebSocketSession session, Object json, Object token) {
        try {
            sendMessage(session,json);
        }catch (Exception e){
            if(session != null){
                try {
                    session.close();
                    remove(token);
                }catch (Exception ex){
                    remove(token);
                }
            }
        }
    }

    private static void sendMessage(WebSocketSession webSocketSession, Object json) throws IOException {
        if(ObjectUtil.isEmpty(webSocketSession)){
            return;
        }
        String s = objectMapper.writeValueAsString(json);
        synchronized (webSocketSession) {
            webSocketSession.sendMessage(new TextMessage(s));
        }
    }

}
