package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.HandState;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class HandStateMessage implements Message {
    public final HandState payload;

    public HandStateMessage(HandState payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.HAND_STATE;
    }
}
