package ru.itis.variaciones.core.services;

import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.core.utils.ContextUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

//Ты понимаешь, но ты не можешь писать

public class DeckService {
    public DeckModel generateDeckExtended(){
        int count = 0;
        List<CardModel> cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for(Value value : Value.values()){
                count+=1;
                cards.add(new CardModel(suit,value));
            }
        }
        return new DeckModel(count, cards);
    }
    public DeckModel generateDeckStandard(){
        int count = 0;
        Value[] values = Value.values();
        List<CardModel> cards = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for(int idx = 4; idx < values.length; idx++){
                count+=1;
                cards.add(new CardModel(suit,values[idx]));
            }
        }
        return new DeckModel(count, cards);
    }

    public DeckModel generateDeckCustom(CardModel... cards) {
        return new DeckModel(cards.length, new ArrayList<>(List.of(cards)));
    }

    public DeckModel shuffleDeck(DeckModel deckModel){
        int num = deckModel.getCount();
        List<CardModel> cards = deckModel.getCards();
        Random random = (Random) ContextUtil.getMap().get("random");
        for(int numb = num-1; numb >= 0; numb--){
            int rand = random.nextInt(0,num);
            CardModel temp = cards.get(numb);
            cards.set(numb, cards.get(rand));
            cards.set(rand, temp);
        }
        deckModel.setCards(cards);
        return deckModel;
    }

    public boolean cardComparison(CardModel cardModel1, CardModel cardModel2){
        if (cardModel1.getSuit().equals(cardModel2.getSuit()) || cardModel1.getValue().equals(cardModel2.getValue())){
            return true;
        }
        return false;
    }

    public void addToTrumped(DeckModel trumpedCards, CardModel cardModel){
        trumpedCards.getCards().add(cardModel);
    }



    public DeckModel createTrumpDeck(){
        return new DeckModel(0,new ArrayList<CardModel>());
    }

    public CardModel getCardByInd(PlayerModel playerModel){
        Scanner scanner = (Scanner) ContextUtil.getMap().get("scanner");
        System.out.println("Выберите карту от 1 до "+playerModel.getHand().size()+":");
        int index = scanner.nextInt()-1;

        System.out.println("LOG: CHOISE CARD");
        System.out.println(playerModel.getHand().get(index));

        return playerModel.getHand().get(index);
    }
}