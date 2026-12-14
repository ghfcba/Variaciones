package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.ErrorState;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class ErrorMessage implements Message {
    public final ErrorState payload;

    public ErrorMessage(ErrorState payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.ERROR;
    }
}
