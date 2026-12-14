package ru.itis.variaciones.protocol.messages.messageType;

import lombok.Getter;
import ru.itis.variaciones.protocol.dto.TakeCard;
import ru.itis.variaciones.protocol.messages.MessageType;

@Getter
public class TakeCardMessage implements Message {
    public final TakeCard payload;

    public TakeCardMessage(TakeCard payload) {
        this.payload = payload;
    }

    @Override
    public MessageType type() {
        return MessageType.TAKE_CARD;
    }
}
