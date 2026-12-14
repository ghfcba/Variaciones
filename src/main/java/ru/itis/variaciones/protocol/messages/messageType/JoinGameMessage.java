package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.JoinGame;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class JoinGameMessage implements Message {
    public final JoinGame payload;

    public JoinGameMessage(JoinGame payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.JOIN_GAME;
    }
}
