package ru.itis.variaciones.services;

import ru.itis.variaciones.enums.Suit;
import ru.itis.variaciones.enums.Value;
import ru.itis.variaciones.models.DeckModel;
import ru.itis.variaciones.models.CardModel;
import ru.itis.variaciones.models.PlayerModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//Ты понимаешь, но ты не можешь писать

public class DeckService {
    public DeckModel generateDeckStandard(){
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
    public DeckModel shuffleDeck(DeckModel deckModel){
        int num = deckModel.getCount();
        List<CardModel> cards = deckModel.getCards();
        Random random = new Random();
        for(int numb = num-1; numb >= 0; numb--){
            int rand = random.nextInt(0,num);
            cards.set(numb, cards.get(rand));
            cards.set(rand, cards.get(numb));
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
    public void oneTurn(PlayerModel playerModel, DeckModel deck, DeckModel trumped){
        CardModel cardModel = deck.getCards().get(0);
        deck.getCards().remove(0);
        addToTrumped(trumped, cardModel);
        if(trumped.getCards().size()>1){
            if(cardComparison(trumped.getCards().get(trumped.getCards().size()-2), cardModel)) {
                playerModel.setHand(trumped.getCards());
            }
        }else{
            return;
        }
    }
    public DeckModel createTrumpDeck(){
        return new DeckModel(0,new ArrayList<CardModel>());
    }
}
