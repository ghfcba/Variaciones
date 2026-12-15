package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.server.DeckSize;

import java.util.ArrayList;
import java.util.List;

@Getter
public class StartGame {
    private final DeckSize deckSize;
    private final List<PlayerModel> players;

    public StartGame(DeckSize deckSize, List<PlayerModel> players) {
        this.deckSize = deckSize;
        this.players = players;
    }

    @Override
    public String toString() {
        return "StartGame{" +
                "players=" + players +
                '}';
    }
}
