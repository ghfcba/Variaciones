package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.GameOver;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class GameOverMessage implements Message{
    public final GameOver payload;

    public GameOverMessage(GameOver payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.GAME_OVER;
    }

}
