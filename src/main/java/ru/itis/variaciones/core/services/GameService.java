package ru.itis.variaciones.core.services;

import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.core.utils.ContextUtil;

import java.util.ArrayList;
import java.util.List;

public class GameService {
    DeckService deckService = (DeckService) ContextUtil.getMap().get("deckService");

    public void startGame(List<PlayerModel> players, DeckModel deck) {
        boolean flag = true;
        DeckModel trumpedDeck = deckService.createTrumpDeck();

        int cnt = 1;

        while (flag) {
            System.out.println("LOG: ROUND " + cnt);
            round(players, deck, trumpedDeck);
            cnt++;
            if (deck.getCards().size() == 0) {
                flag = handsCheck(players);
            }
        }
    }

    public void oneTurn(PlayerModel playerModel, DeckModel deck, DeckModel trumped){
        System.out.println("LOG: TRUMP AFTER BEGINNING OF THE ROUND");
        System.out.println(trumped);
        if (!playerModel.getHand().isEmpty()){
            handTurn(trumped,playerModel);
        }else{
            if (deck.getCards().isEmpty()){
                return;
            }
            CardModel cardModel = deck.getCards().get(0);
            deck.getCards().remove(0);
            deckService.addToTrumped(trumped, cardModel);
            if(trumped.getCards().size()>1){
                if(deckService.cardComparison(trumped.getCards().get(trumped.getCards().size()-2), cardModel)) {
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

    public void round(List<PlayerModel> players, DeckModel deckModel, DeckModel trumped) {
        for (PlayerModel player : players) {
            System.out.println("LOG: TURN PLAYER NUMBER: "+ player.getUserId());
            oneTurn(player, deckModel, trumped);
        }
    }

    public void handTurn(DeckModel gameTrumped, PlayerModel playerModel){
        List<CardModel> handPlayer = playerModel.getHand();
        System.out.println("LOG: PLAYER HAND:");
        System.out.println(handPlayer);
        CardModel cardModel = deckService.getCardByInd(playerModel);
        deckService.addToTrumped(gameTrumped,cardModel);
        handPlayer.remove(cardModel);
        playerModel.setHand(handPlayer);
    }


    public boolean handsCheck(List<PlayerModel> players) {
        List<Integer> freeHand = new ArrayList<>();

        List<PlayerModel> playerForForEach = new ArrayList<>(players);

        for (PlayerModel player : playerForForEach) {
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

    public List<PlayerModel> checkGameResult(List<PlayerModel> players) {
        List<PlayerModel> freeHand = new ArrayList<>();

        for (PlayerModel player : players) {
            if (player.getHand().isEmpty()) {
                freeHand.add(player);
            }
        }

        if (freeHand.size() == players.size()) {
            return new ArrayList<>();
        }

        if (freeHand.size() + 1 == players.size()) {
            return freeHand;
        }

        return null;
    }
}
