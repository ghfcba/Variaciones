package ru.itis.variaciones.services;

import ru.itis.variaciones.enums.Suit;
import ru.itis.variaciones.enums.Value;
import ru.itis.variaciones.models.DeckModel;
import ru.itis.variaciones.models.CardModel;
import ru.itis.variaciones.models.PlayerModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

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
        if(playerModel.getHand().size()>0){
            handTurn(trumped,playerModel);
        }else{
            CardModel cardModel = deck.getCards().get(0);
            deck.getCards().remove(0);
            addToTrumped(trumped, cardModel);
            System.out.println("БИТА ПОСЛЕ НАЧАЛА РАУНДА");
            System.out.println(trumped);
            if(trumped.getCards().size()>1){
                if(cardComparison(trumped.getCards().get(trumped.getCards().size()-2), cardModel)) {
                    List<CardModel> list = trumped.getCards();
                    playerModel.setHand(new ArrayList<>(list));
                    trumped.setCards(new ArrayList<>());
                    trumped.setCount(0);
                    System.out.println("Бита после взятия");
                    System.out.println(trumped);
                }
            }else{
                return;
            }
        }
    }

    public DeckModel createTrumpDeck(){
        return new DeckModel(0,new ArrayList<CardModel>());
    }

    public CardModel getCardByInd(PlayerModel playerModel){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выберите карту от 1 до "+playerModel.getHand().size()+":");
        int index = scanner.nextInt()-1;

        System.out.println("CHOISE CARD");
        System.out.println(playerModel.getHand().get(index));

        return playerModel.getHand().get(index);
    }

    public void handTurn(DeckModel gameTrumped, PlayerModel playerModel){
        CardModel cardModel = getCardByInd(playerModel);
        addToTrumped(gameTrumped,cardModel);
        List<CardModel> handPlayer = playerModel.getHand();
        handPlayer.remove(cardModel);
        playerModel.setHand(handPlayer);
    }
}
