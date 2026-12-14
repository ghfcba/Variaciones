package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.PlayerModel;

import java.util.ArrayList;
import java.util.List;

@Getter
public class StartGame {
    private final List<PlayerModel> players;

    public StartGame(List<PlayerModel> players) {
        this.players = new ArrayList<>(players);
    }

    @Override
    public String toString() {
        return "StartGame{" +
                "players=" + players +
                '}';
    }
}
