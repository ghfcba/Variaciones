package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.CardModel;

@Getter
public class DrawCard {
    private int playerId;
    private CardModel cardModel;
}
