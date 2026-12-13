package ru.itis.variaciones.core.models;

import lombok.Getter;
import lombok.Setter;
import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;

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
