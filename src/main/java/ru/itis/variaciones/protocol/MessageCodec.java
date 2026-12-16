package ru.itis.variaciones.protocol;

import ru.itis.variaciones.core.enums.DeckSize;
import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;
import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.protocol.dto.*;
import ru.itis.variaciones.protocol.messages.messageType.*;

import java.util.ArrayList;
import java.util.List;

public class MessageCodec {
    String decodeDel = "\\|";
    String encodeDel = "|";


    public String enCode(Message message) {
        if (message instanceof DrawCardMessage drawCardMessage) {
            return enCodeDrawCard(drawCardMessage);
        }
        if (message instanceof ErrorMessage errorMessage) {
            return enCodeError(errorMessage);
        }
        if (message instanceof GameStateMessage gameStateMessage) {
            return enCodeGameState(gameStateMessage);
        }
        if (message instanceof HandStateMessage handStateMessage) {
            return enCodeHandState(handStateMessage);
        }
        if (message instanceof JoinGameMessage joinGameMessage) {
            return enCodeJoinGame(joinGameMessage);
        }
        if (message instanceof StartGameMessage startGameMessage) {
            return enCodeStartGame(startGameMessage);
        }
        if (message instanceof TakeCardMessage takeCardMessage) {
            return enCodeTakeCard(takeCardMessage);
        }
        if (message instanceof GameOverMessage gameOverMessage) {
            return enCodeGameOver(gameOverMessage);
        }
        throw new IllegalArgumentException();
    }

    public String enCodeDrawCard(DrawCardMessage message) {
        DrawCard payload = message.getPayload();
        String line = "DRAW_CARD" + encodeDel + payload.getPlayerId() + encodeDel + payload.getCardModel().getSuit() + encodeDel + payload.getCardModel().getValue();
        return line;
    }

    public String enCodeError(ErrorMessage message) {
        ErrorState payload = message.getPayload();
        String line = "ERROR" + encodeDel + payload.getError();
        return line;
    }

    public String enCodeGameState(GameStateMessage message) {
        GameState gameState = message.getPayload();
        String line = "GAME_STATE" + encodeDel;
        List<PlayerModel> players = gameState.getPlayers();
        for (PlayerModel eachPLayer : players) {
            line += eachPLayer.getUserId() + "/";
            for (CardModel cardInHand : eachPLayer.getHand()) {
                line += cardInHand.getSuit() + ":" + cardInHand.getValue() + ",";
            }
            line += "!";
        }
        line += encodeDel + gameState.getDeckCount()
                + encodeDel + gameState.getTrumpedCount()
                + encodeDel + gameState.getRound()
                + encodeDel + gameState.getCurrentPlayerId();
        return line;
//"ACTION"| pId/s:v,s:v,ect . pId/s:v,s:v,ect . pId/s:v,s:v,ect . ECT|DECKCNT|TRUMPCNT|ROUND
    }

    public String enCodeHandState(HandStateMessage message) {
        String line = "HAND_STATE" + encodeDel + message.getPayload().getPlayerId() + encodeDel;
        for (CardModel cardModel : message.getPayload().getCardsInHand()) {
            line += cardModel.getSuit() + ":" + cardModel.getValue() + ",";
        }
        return line;
    }

    public String enCodeJoinGame(JoinGameMessage message) {
        String line = "JOIN_GAME" + encodeDel + Integer.toString(message.getPayload().getPlayersCount());
        return line;
    }

    public String enCodeStartGame(StartGameMessage message) {
        String line = "START_GAME" + encodeDel + Integer.toString(message.getPayload().getPlayers().size()) + encodeDel + message.getPayload().getDeckSize();
        return line;
    }

    public String enCodeTakeCard(TakeCardMessage message) {
        String line = "TAKE_CARD" + encodeDel;
        for (CardModel cardModel : message.getPayload().getCardModel()) {
            line += cardModel.getSuit() + ":" + cardModel.getValue() + ",";
        }
        line += encodeDel + message.getPayload().getPlayerId();
        return line;

    }

    public String enCodeGameOver(GameOverMessage message) {
        String line = "GAME_OVER" + encodeDel;
        List<PlayerModel> winners = message.getPayload().getWinners();
        for (PlayerModel player : winners) {
            line += player.getUserId() + ",";
        }
        return line;
    }


    public Message deCode(String line) {
        String[] arrayLine = line.split(decodeDel);
        if (arrayLine[0].equals("DRAW_CARD")) {
            return new DrawCardMessage(deCodeDraw(line));
        }
        if (arrayLine[0].equals("ERROR")) {
            return new ErrorMessage(deCodeError(line));
        }
        if (arrayLine[0].equals("GAME_STATE")) {
            return new GameStateMessage(deCodeGameState(line));
        }
        if (arrayLine[0].equals("HAND_STATE")) {
            return new HandStateMessage(deCodeHand(line));
        }
        if (arrayLine[0].equals("JOIN_GAME")) {
            return new JoinGameMessage(deCodeJoin(line));
        }
        if (arrayLine[0].equals("START_GAME")) {
            return new StartGameMessage(deCodeStart(line));
        }
        if (arrayLine[0].equals("TAKE_CARD")) {
            return new TakeCardMessage(deCodeTake(line));
        }
        if (arrayLine[0].equals("GAME_OVER")) {
            return new GameOverMessage(deCodeGameOver(line));
        }
        throw new IllegalArgumentException();
    }

    public DrawCard deCodeDraw(String line) {
        String[] lineArr = line.split(decodeDel);
        Suit suit = Suit.valueOf(lineArr[2]);
        Value value = Value.valueOf(lineArr[3]);
        CardModel cardModel = new CardModel(suit, value);
        return new DrawCard(Integer.parseInt(lineArr[1]), cardModel);
    }

    public ErrorState deCodeError(String line) {
        String[] lineArr = line.split(decodeDel);
        return new ErrorState(lineArr[1]);
    }

    public GameState deCodeGameState(String line) {
        String[] lineArr = line.split(decodeDel);
        String[] playersArr = lineArr[1].split("!");
        List<PlayerModel> players = new ArrayList<>();
        for (String eachPlayer : playersArr) {
            String[] playerModelArr = eachPlayer.split("/", 2);
            int playerId = Integer.parseInt(playerModelArr[0]);
            List<CardModel> cardsInHand = new ArrayList<>();

            if (!playerModelArr[1].isEmpty()) {
                for (String cardText : playerModelArr[1].split(",")) {
                    String[] card = cardText.split(":");
                    cardsInHand.add(new CardModel(
                            Suit.valueOf(card[0]),
                            Value.valueOf(card[1])
                    ));
                }
            }
            players.add(new PlayerModel(playerId, cardsInHand));
        }
        int deckCount = Integer.parseInt(lineArr[2]);
        int trumpedCount = Integer.parseInt(lineArr[3]);
        int round = Integer.parseInt(lineArr[4]);
        int currentPlayerId = Integer.parseInt(lineArr[5]);
        return new GameState(players, deckCount, trumpedCount, round, currentPlayerId);
    }

    public HandState deCodeHand(String line) {
        String[] lineArr = line.split(decodeDel, -1);
        List<CardModel> cardsInHand = new ArrayList<>();
        if (!lineArr[2].isEmpty()) {
            String[] splitForEachCard = lineArr[2].split(",");
            for (String str : splitForEachCard) {
                String[] card = str.split(":");
                cardsInHand.add(new CardModel(
                        Suit.valueOf(card[0]),
                        Value.valueOf(card[1])
                ));
            }
        }
        return new HandState(Integer.parseInt(lineArr[1]), cardsInHand);
    }

    public JoinGame deCodeJoin(String line) {
        String[] lineArr = line.split(decodeDel);
        return new JoinGame(Integer.parseInt(lineArr[1]));
    }

    public StartGame deCodeStart(String line) {
        int lineArr = Integer.parseInt(line.split(decodeDel)[1]);
        List<PlayerModel> players = new ArrayList<>();
        for (int i = 1; i <= lineArr; i++) {
            players.add(new PlayerModel(i));
        }
        DeckSize deckSize = DeckSize.valueOf(line.split(decodeDel)[2]);
        return new StartGame(deckSize, players);
    }


    public TakeCard deCodeTake(String line) {
        String[] lineArr = line.split(decodeDel);
        String[] splitForEachCard = lineArr[1].split(",");
        List<CardModel> takeCard = new ArrayList<>();
        for (String str : splitForEachCard) {
            String[] card = str.split(":");
            takeCard.add(new CardModel(Suit.valueOf(card[0]), Value.valueOf(card[1])));
        }
        return new TakeCard(takeCard, Integer.parseInt(lineArr[2]));
    }

    public GameOver deCodeGameOver(String line) {
        String[] lineArr = line.split(decodeDel, -1);
        List<PlayerModel> winners = new ArrayList<>();
        if (!lineArr[1].isEmpty()) {
            for (String eachPlayer : lineArr[1].split(",")) {
                winners.add(new PlayerModel(Integer.parseInt(eachPlayer)));
            }
        }
        return new GameOver(winners);
    }
}
