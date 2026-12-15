package ru.itis.variaciones.server;

import ru.itis.variaciones.protocol.messages.messageType.Message;

public interface MessageSender {
    void broadcast(Message message);

    void sendTo(int playerId, Message message);
}

