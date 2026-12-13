package ru.itis.variaciones.protocol.messages.messageType;

import ru.itis.variaciones.protocol.messages.MessageType;

public class GameStateMessage implements Message {
    @Override
    public MessageType type() {
        return MessageType.GAME_STATE;
    }
}
