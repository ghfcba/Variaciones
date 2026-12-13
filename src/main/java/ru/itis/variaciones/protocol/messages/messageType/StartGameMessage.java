package ru.itis.variaciones.protocol.messages.messageType;

import ru.itis.variaciones.protocol.messages.MessageType;

public class StartGameMessage implements Message {
    @Override
    public MessageType type() {
        return MessageType.START_GAME;
    }
}
