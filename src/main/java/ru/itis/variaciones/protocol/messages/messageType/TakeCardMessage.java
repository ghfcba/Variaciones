package ru.itis.variaciones.protocol.messages.messageType;

import ru.itis.variaciones.protocol.messages.MessageType;

public class TakeCardMessage implements Message {
    @Override
    public MessageType type() {
        return MessageType.TAKE_CARD;
    }
}
