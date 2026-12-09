package ru.itis.variaciones.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PlayerModel {
    private int userId;
    private List<CardModel> hand;

}
