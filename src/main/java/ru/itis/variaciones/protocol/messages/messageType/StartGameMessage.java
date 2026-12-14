package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.StartGame;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class StartGameMessage implements Message {
    public final StartGame payload;

    public StartGameMessage(StartGame payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.START_GAME;
    }
}
