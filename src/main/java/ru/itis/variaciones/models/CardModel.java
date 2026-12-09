package ru.itis.variaciones.models;

import lombok.Getter;
import lombok.Setter;
import ru.itis.variaciones.enums.Suit;
import ru.itis.variaciones.enums.Value;

@Getter
@Setter
public class CardModel {
    private Suit suit;
    private Value value;

    public CardModel(Suit suit, Value value){
        this.suit = suit;
        this.value = value;
    }

    @Override
    public String toString() {
        return "CardModel{" +
                "suit=" + suit +
                ", value=" + value +
                '}';
    }
}
