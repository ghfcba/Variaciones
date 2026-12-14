package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.CardModel;

@Getter
public class DrawCard {
    private final int playerId;
    private final CardModel cardModel;

    public DrawCard(int playerId, CardModel cardModel) {
        this.playerId = playerId;
        this.cardModel = cardModel;
    }

    @Override
    public String toString() {
        return "DrawCard{" +
                "playerId=" + playerId +
                ", cardModel=" + cardModel +
                '}';
    }
}
