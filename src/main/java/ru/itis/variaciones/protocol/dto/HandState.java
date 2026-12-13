package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.CardModel;

import java.util.List;

@Getter
public class HandState {
    private int playerId;
    private List<CardModel> cardsInHand;
}
