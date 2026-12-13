package ru.itis.variaciones.protocol.messages.messageType;

import ru.itis.variaciones.protocol.messages.MessageType;

public class JoinGameMessage implements Message {
    @Override
    public MessageType type() {
        return MessageType.JOIN_GAME;
    }
}
