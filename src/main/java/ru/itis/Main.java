package ru.itis;

import ru.itis.variaciones.enums.Suit;
import ru.itis.variaciones.enums.Value;
import ru.itis.variaciones.models.DeckModel;
import ru.itis.variaciones.models.CardModel;
import ru.itis.variaciones.models.PlayerModel;
import ru.itis.variaciones.services.DeckService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DeckService deckService = new DeckService();
        PlayerModel playerModel = new PlayerModel(1, new ArrayList<CardModel>());
        PlayerModel player1 = new PlayerModel(2, new ArrayList<CardModel>());
        DeckModel deckModel = deckService.generateDeckStandard();
        deckService.shuffleDeck(deckModel);
        DeckModel trumped = deckService.createTrumpDeck();
        List<PlayerModel> players = Arrays.asList(playerModel, player1);


        DeckModel deck = deckService.generateDeckCustom(
                new CardModel(Suit.SPADES, Value.ACE),
                new CardModel(Suit.HEARTS, Value.SEVEN),
                new CardModel(Suit.HEARTS, Value.NINE)
        );

        List<CardModel> cards = deck.getCards();

        for (CardModel card : cards) {
            System.out.println(card);
        }

        deckService.startGame(players, deck);

    }
}