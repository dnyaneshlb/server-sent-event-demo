package com.upskill;

import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

import static java.lang.System.out;

public class TextWebsocketHandler extends TextWebSocketHandler {


    private CopyOnWriteArrayList<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        out.println("Established new session"+ session.getId());
        session.sendMessage(new TextMessage("Welcome to the websocket session"));
    }


    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        out.println("Received message "+ message.getPayload());
    sessions.stream().filter(WebSocketSession::isOpen)
        .forEach(s -> {
            try {
                s.sendMessage(new TextMessage(message.getPayload()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        out.println("Connection closed for session " + session.getId() + status.getReason());
        session.close(status);
    }


    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        out.println("Transport error in for session " + session.getId() + exception.getMessage());
    }
}
