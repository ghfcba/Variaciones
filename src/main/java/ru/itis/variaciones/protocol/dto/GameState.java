package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.PlayerModel;

import java.util.ArrayList;
import java.util.List;

@Getter
public class GameState {
    private final List<PlayerModel> players;
    private final int deckCount;
    private final int trumpedCount;
    private final int round;

    public GameState(List<PlayerModel> players, int deckCount, int trumpedCount, int round) {
        this.players = new ArrayList<>(players);
        this.deckCount = deckCount;
        this.trumpedCount = trumpedCount;
        this.round = round;
    }
}
