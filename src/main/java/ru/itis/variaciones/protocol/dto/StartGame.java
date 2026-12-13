package ru.itis.variaciones.protocol.dto;

import lombok.Getter;
import ru.itis.variaciones.core.models.PlayerModel;

import java.util.List;

@Getter
public class StartGame {
    private List<PlayerModel> players;
}
