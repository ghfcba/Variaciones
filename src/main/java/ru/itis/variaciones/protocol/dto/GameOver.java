package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.PlayerModel;

import java.util.List;

@Getter
public class GameOver {
    private final List<PlayerModel> winners;

    public GameOver(List<PlayerModel> winners) {
        this.winners = winners;
    }
}
