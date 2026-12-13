package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.CardModel;

import java.util.List;

@Getter
public class TakeCard {
    private List<CardModel> cardModel;
    private int playerId;
}
