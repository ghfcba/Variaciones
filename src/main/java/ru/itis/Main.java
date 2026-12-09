package ru.itis;

import ru.itis.variaciones.enums.Suit;
import ru.itis.variaciones.enums.Value;
import ru.itis.variaciones.models.DeckModel;
import ru.itis.variaciones.models.CardModel;
import ru.itis.variaciones.models.PlayerModel;
import ru.itis.variaciones.services.DeckService;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DeckService deckService = new DeckService();
        PlayerModel playerModel = new PlayerModel(new ArrayList<CardModel>());
        DeckModel deckModel = deckService.generateDeckStandard();
        deckService.shuffleDeck(deckModel);
        DeckModel trumped = deckService.createTrumpDeck();
        deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());deckService.oneTurn(playerModel, deckModel,trumped);
        System.out.println(playerModel.getHand());
    }
}