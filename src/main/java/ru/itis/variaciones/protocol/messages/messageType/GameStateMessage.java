package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.GameState;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class GameStateMessage implements Message {
    public final GameState payload;

    public GameStateMessage(GameState payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.GAME_STATE;
    }
}
