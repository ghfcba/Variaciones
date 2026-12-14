package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.CardModel;

import java.util.ArrayList;
import java.util.List;

@Getter
public class HandState {
    private final int playerId;
    private final List<CardModel> cardsInHand;

    public HandState(int playerId, List<CardModel> cardsInHand) {
        this.playerId = playerId;
        this.cardsInHand = new ArrayList<>(cardsInHand);
    }
}
