package ru.itis;

import ru.itis.variaciones.enums.Suit;
import ru.itis.variaciones.enums.Value;
import ru.itis.variaciones.models.DeckModel;
import ru.itis.variaciones.models.CardModel;
import ru.itis.variaciones.services.DeckService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DeckService deckService = new DeckService();
        CardModel cardModel1 = new CardModel(Suit.CLUBS, Value.TWO);
        CardModel cardModel2 = new CardModel(Suit.DIAMONDS, Value.EIGHT);
        CardModel cardModel3 = new CardModel(Suit.CLUBS, Value.EIGHT);
        System.out.println(deckService.cardComparison(cardModel1,cardModel2));
        System.out.println(deckService.cardComparison(cardModel3,cardModel2));

    }
}