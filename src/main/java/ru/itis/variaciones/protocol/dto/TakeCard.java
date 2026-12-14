package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.CardModel;

import java.util.List;

@Getter
public class TakeCard {
    private final List<CardModel> cardModel;
    private final int playerId;

    public TakeCard(List<CardModel> cardModel, int playerId) {
        this.cardModel = cardModel;
        this.playerId = playerId;
    }
}
