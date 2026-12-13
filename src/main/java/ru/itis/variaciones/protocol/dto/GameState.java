package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.PlayerModel;

import java.util.List;

@Getter
public class GameState {
    private List<PlayerModel> players;
    private int deckCount;
    private int trumpedCount;
    private int round;
}
