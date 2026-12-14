package ru.itis.variaciones.protocol.dto;

import lombok.Getter;

@Getter
public class JoinGame {
    private final int playersCount;

    public JoinGame(int playersCount) {
        this.playersCount = playersCount;
    }

    @Override
    public String toString() {
        return "JoinGame{" +
                "playersCount=" + playersCount +
                '}';
    }
}
