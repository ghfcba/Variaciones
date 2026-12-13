package ru.itis.variaciones.core.services;

import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.PlayerModel;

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
        Random random = new Random();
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

    public void oneTurn(PlayerModel playerModel, DeckModel deck, DeckModel trumped){
        System.out.println("LOG: TRUMP AFTER BEGINNING OF THE ROUND");
        System.out.println(trumped);
        if(playerModel.getHand().size()>0){
            handTurn(trumped,playerModel);
        }else{
            if (deck.getCards().size() == 0){
                return;
            }
            CardModel cardModel = deck.getCards().get(0);
            deck.getCards().remove(0);
            addToTrumped(trumped, cardModel);
            if(trumped.getCards().size()>1){
                if(cardComparison(trumped.getCards().get(trumped.getCards().size()-2), cardModel)) {
                    List<CardModel> list = trumped.getCards();
                    playerModel.setHand(new ArrayList<>(list));
                    trumped.setCards(new ArrayList<>());
                    trumped.setCount(0);
                    System.out.println("LOG: TRUMP AFTER TOUCH");
                    System.out.println(trumped);
                }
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

        System.out.println("LOG: CHOISE CARD");
        System.out.println(playerModel.getHand().get(index));

        return playerModel.getHand().get(index);
    }

    public void handTurn(DeckModel gameTrumped, PlayerModel playerModel){
        List<CardModel> handPlayer = playerModel.getHand();
        System.out.println("LOG: PLAYER HAND:");
        System.out.println(handPlayer);
        CardModel cardModel = getCardByInd(playerModel);
        addToTrumped(gameTrumped,cardModel);
        handPlayer.remove(cardModel);
        playerModel.setHand(handPlayer);
    }

    public void round(List<PlayerModel> players, DeckModel deckModel, DeckModel trumped) {
        for (PlayerModel player : players) {
            System.out.println("LOG: TURN PLAYER NUMBER: "+ player.getUserId());
            oneTurn(player, deckModel, trumped);
        }
    }

    public boolean handsCheck(List<PlayerModel> players) {
        List<Integer> freeHand = new ArrayList<>();

        List<PlayerModel> playerForForEachEpta = new ArrayList<>(players);

        for (PlayerModel player : playerForForEachEpta) {
            if (player.getHand().size() == 0) {
                freeHand.add(player.getUserId());
            }
        }
        if (players.size() == freeHand.size()) {
            System.out.println("НИЧЬЯ");
            return false;
        } else if (freeHand.size() + 1 == players.size()) {
            System.out.print("ПОБЕДИТЕЛИ ГОЛОДНЫХ ИГР:");
            for (int id : freeHand) {
                System.out.print(" " + id);
            }
            return false;
        }

        return true;
    }

    public void startGame (List<PlayerModel> players, DeckModel deck) {
        boolean flag = true;
        DeckModel trumpesDeck = createTrumpDeck();

        int cnt = 1;

        while (flag) {
            System.out.println("LOG: ROUND " + cnt);
            round(players, deck, trumpesDeck);
            cnt++;
            if (deck.getCards().size() == 0) {
                flag = handsCheck(players);
            }
        }
    }
}