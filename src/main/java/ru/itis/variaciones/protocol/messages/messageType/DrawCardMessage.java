package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.DrawCard;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class DrawCardMessage implements Message {
    private final DrawCard payload;

    public DrawCardMessage(DrawCard payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.DRAW_CARD;
    }
}
