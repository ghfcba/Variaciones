package ru.itis.variaciones.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class DeckModel {
    private int count;
    private List<CardModel> cards;

    public DeckModel(int count, List<CardModel> cards){
        this.count = count;
        this.cards = cards;
    }

    @Override
    public String toString() {
        System.out.println("DECK");
        return cards.toString();
    }
}
