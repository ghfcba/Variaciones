package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.Error;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class ErrorMessage implements Message {
    public final Error payload;

    public ErrorMessage(Error payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.ERROR;
    }
}
