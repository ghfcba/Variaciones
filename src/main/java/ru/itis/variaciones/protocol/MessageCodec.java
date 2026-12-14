package ru.itis.variaciones.protocol;

import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;
import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.protocol.dto.*;
import ru.itis.variaciones.protocol.messages.messageType.*;

import java.util.ArrayList;
import java.util.List;

public class MessageCodec {
    public String enCode(Message message){
        if (message instanceof DrawCardMessage drawCardMessage) {
            return enCodeDrawCard(drawCardMessage);
        }
        if (message instanceof ErrorMessage errorMessage) {
            return enCodeError(errorMessage);
       }
//        if (message instanceof GameStateMessage gameStateMessage) {
//            return enCodeGameState(gameStateMessage);
//        }
//        if (message instanceof HandStateMessage handStateMessage) {
//            return enCodeHandState(handStateMessage);
//        }
        if (message instanceof JoinGameMessage joinGameMessage) {
            return enCodeJoinGame(joinGameMessage);
        }
        if (message instanceof StartGameMessage startGameMessage) {
            return enCodeStartGame(startGameMessage);
        }
//        if (message instanceof TakeCardMessage takeCardMessage) {
//            return enCodeTakeCard(takeCardMessage);
//        }
        throw new IllegalArgumentException();
    }

    public String enCodeDrawCard(DrawCardMessage message) {
        DrawCard payload = message.getPayload();
        String line = "DRAW|" + payload.getPlayerId() + "|" + payload.getCardModel().getSuit() + "|" + payload.getCardModel().getValue();
        return line;
    }

    public String enCodeError(ErrorMessage message) {
        ErrorState payload = message.getPayload();
        String line = "ERROR|"+payload.getError();
        return line;
    }

//    public String enCodeGameState(GameStateMessage message) {
//
//    }
//
    public String enCodeHandState(HandStateMessage message) {
        // стринг списка
        String line = "HAND|" + message.getPayload().getPlayerId() + "|";
        for(CardModel cardModel : message.getPayload().getCardsInHand()) {
            line += cardModel.getSuit() + ":" + cardModel.getValue() + ",";
        }
        return line;
    }
//
    public String enCodeJoinGame(JoinGameMessage message) {
        String line = "JOIN|" + Integer.toString(message.getPayload().getPlayersCount());
        return line;
    }

    public String enCodeStartGame(StartGameMessage message) {
        String line = "START|" + Integer.toString(message.getPayload().getPlayers().size());
        return line;
    }
//
//    public String enCodeTakeCard(TakeCardMessage message) {
//
//    }


    public Message deCode(String line) {
        String[] arrayLine = line.split("\\|");
        if (arrayLine[0].equals("DRAW")) {
            return new DrawCardMessage(deCodeDraw(line));
        }
        if (arrayLine[0].equals("ERROR")) {
            return new ErrorMessage(deCodeError(line));
        }
//        if (arrayLine[0].equals("ACTION")) {
//            return new GameStateMessage(deCodeAction(line));
//        }
        if (arrayLine[0].equals("HAND")) {
            return new HandStateMessage(deCodeHand(line));
        }
        if (arrayLine[0].equals("JOIN")) {
            return new JoinGameMessage(deCodeJoin(line));
        }
        if (arrayLine[0].equals("START")) {
            return new StartGameMessage(deCodeStart(line));
        }
//        if (arrayLine[0].equals("TAKE")) {
//            return new TakeCardMessage(deCodeTake(line));
//        }
        throw new IllegalArgumentException();
    }
    public DrawCard deCodeDraw(String line){
        String[] lineArr = line.split("\\|");
        Suit suit = Suit.valueOf(lineArr[2]);
        Value value = Value.valueOf(lineArr[3]);
        CardModel cardModel = new CardModel(suit,value);
        return new DrawCard(Integer.parseInt(lineArr[1]),cardModel);
    }
    public ErrorState deCodeError(String line){
        String[] lineArr = line.split("\\|");
        return new ErrorState(lineArr[1]);
    }
//    public GameState deCodeAction(String line){
//
//    }
    public HandState deCodeHand(String line){
        String[] lineArr = line.split("|");
        String[] splitForEachCard = lineArr[2].split(",");
        List<CardModel> cardsInHand = new ArrayList<>();
        for(String str : splitForEachCard){
            String[] card = str.split(":");
            cardsInHand.add(new CardModel(Suit.valueOf(card[0]), Value.valueOf(card[1])));
        }
        return new HandState(Integer.parseInt(lineArr[1]), cardsInHand);

    }
    public JoinGame deCodeJoin(String line){
        String[] lineArr = line.split("\\|");
        return new JoinGame(Integer.parseInt(lineArr[1]));
    }
    public StartGame deCodeStart(String line){
        int lineArr = Integer.parseInt(line.split("\\|")[1]);
        List<PlayerModel> players = new ArrayList<>();
        for (int i = 1; i <= lineArr; i++) {
            players.add(new PlayerModel(i, new ArrayList<CardModel>()));
        }
        return new StartGame(players);
    }
//    public TakeCard deCodeTake(String line){
//
//    }

}
