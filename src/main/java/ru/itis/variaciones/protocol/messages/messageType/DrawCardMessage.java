package ru.itis.variaciones.protocol.messages.messageType;

import ru.itis.variaciones.protocol.messages.MessageType;

public class DrawCardMessage implements Message {
    @Override
    public MessageType type() {
        return MessageType.DRAW_CARD;
    }
}
