package ru.itis.variaciones.core.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PlayerModel {
    private int userId;
    private List<CardModel> hand;

    public PlayerModel(List<CardModel> hand) {
        this.hand = hand;
    }

    public PlayerModel(int userId, List<CardModel> hand) {
        this.userId = userId;
        this.hand = hand;
    }

    public PlayerModel(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "PlayerModel{" +
                "userId=" + userId +
                ", hand=" + hand +
                '}';
    }
}
