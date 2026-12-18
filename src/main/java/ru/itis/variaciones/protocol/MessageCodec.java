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
import java.util.StringJoiner;

public class MessageCodec {
    private static final String DELIMITER = "|";
    private static final String SPLIT = "\\|";

    public String enCode(Message message) {
        if (message == null) {
            throw new ProtocolException("Нельзя закодировать null");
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
        throw new ProtocolException("Неизвестный тип сообщения: " + message.getClass().getSimpleName());
    }

    public String enCodeError(ErrorMessage message) {
        String error = message.getPayload().getError();
        requireSafeText(error, "error");
        return "ERROR" + DELIMITER + error;
    }

    public String enCodeGameState(GameStateMessage message) {
        GameState gameState = message.getPayload();
        StringJoiner playerIds = new StringJoiner(",");
        for (PlayerModel player : gameState.getPlayers()) {
            playerIds.add(Integer.toString(player.getUserId()));
        }
        return "GAME_STATE" + DELIMITER + playerIds
                + DELIMITER + gameState.getDeckCount()
                + DELIMITER + gameState.getTrumpedCount()
                + DELIMITER + gameState.getRound()
                + DELIMITER + gameState.getCurrentPlayerId();
    }

    public String enCodeHandState(HandStateMessage message) {
        HandState payload = message.getPayload();
        return "HAND_STATE" + DELIMITER + payload.getPlayerId() + DELIMITER + encodeCards(payload.getCardsInHand());
    }

    public String enCodeJoinGame(JoinGameMessage message) {
        return "JOIN_GAME" + DELIMITER + message.getPayload().getPlayersCount();
    }

    public String enCodeStartGame(StartGameMessage message) {
        StartGame payload = message.getPayload();
        return "START_GAME" + DELIMITER + payload.getPlayers().size() + DELIMITER + payload.getDeckSize();
    }

    public String enCodeTakeCard(TakeCardMessage message) {
        TakeCard payload = message.getPayload();
        return "TAKE_CARD" + DELIMITER + encodeCards(payload.getCardModel()) + DELIMITER + payload.getPlayerId();
    }

    public String enCodeGameOver(GameOverMessage message) {
        StringJoiner winnerIds = new StringJoiner(",");
        for (PlayerModel player : message.getPayload().getWinners()) {
            winnerIds.add(Integer.toString(player.getUserId()));
        }
        return "GAME_OVER" + DELIMITER + winnerIds;
    }

    public Message deCode(String line) {
        String[] parts = splitMessage(line);
        return switch (parts[0]) {
            case "ERROR" -> new ErrorMessage(deCodeError(parts));
            case "GAME_STATE" -> new GameStateMessage(deCodeGameState(parts));
            case "HAND_STATE" -> new HandStateMessage(deCodeHand(parts));
            case "JOIN_GAME" -> new JoinGameMessage(deCodeJoin(parts));
            case "START_GAME" -> new StartGameMessage(deCodeStart(parts));
            case "TAKE_CARD" -> new TakeCardMessage(deCodeTake(parts));
            case "GAME_OVER" -> new GameOverMessage(deCodeGameOver(parts));
            default -> throw new ProtocolException("Неизвестный тип сообщения: " + parts[0]);
        };
    }

    private ErrorState deCodeError(String[] parts) {
        requireParts(parts, 2, "ERROR");
        return new ErrorState(parts[1]);
    }

    private GameState deCodeGameState(String[] parts) {
        requireParts(parts, 6, "GAME_STATE");
        List<PlayerModel> players = new ArrayList<>();
        String playerIds = parts[1];
        if (!playerIds.isEmpty()) {
            for (String playerId : playerIds.split(",")) {
                int id = parseInt(playerId, "playerId");
                requireNonNegative(id, "playerId");
                players.add(new PlayerModel(id, new ArrayList<>()));
            }
        }
        int deckCount = parseNonNegative(parts[2], "deckCount");
        int trumpedCount = parseNonNegative(parts[3], "trumpedCount");
        int round = parseNonNegative(parts[4], "round");
        int currentPlayerId = parseNonNegative(parts[5], "currentPlayerId");
        return new GameState(players, deckCount, trumpedCount, round, currentPlayerId);
    }

    private HandState deCodeHand(String[] parts) {
        requireParts(parts, 3, "HAND_STATE");
        int playerId = parseNonNegative(parts[1], "playerId");
        return new HandState(playerId, decodeCards(parts[2]));
    }

    private JoinGame deCodeJoin(String[] parts) {
        requireParts(parts, 2, "JOIN_GAME");
        return new JoinGame(parseNonNegative(parts[1], "playersCount"));
    }

    private StartGame deCodeStart(String[] parts) {
        requireParts(parts, 3, "START_GAME");
        int playersCount = parseNonNegative(parts[1], "playersCount");
        DeckSize deckSize = parseEnum(DeckSize.class, parts[2], "deckSize");
        List<PlayerModel> players = new ArrayList<>();
        for (int i = 1; i <= playersCount; i++) {
            players.add(new PlayerModel(i, new ArrayList<>()));
        }
        return new StartGame(deckSize, players);
    }

    private TakeCard deCodeTake(String[] parts) {
        requireParts(parts, 3, "TAKE_CARD");
        List<CardModel> cards = decodeCards(parts[1]);
        int playerId = parseNonNegative(parts[2], "playerId");
        return new TakeCard(cards, playerId);
    }

    private GameOver deCodeGameOver(String[] parts) {
        requireParts(parts, 2, "GAME_OVER");
        List<PlayerModel> winners = new ArrayList<>();
        String winnerIds = parts[1];
        if (!winnerIds.isEmpty()) {
            for (String winnerId : winnerIds.split(",")) {
                int id = parseNonNegative(winnerId, "winnerId");
                winners.add(new PlayerModel(id, new ArrayList<>()));
            }
        }
        return new GameOver(winners);
    }

    private String[] splitMessage(String line) {
        if (line == null) {
            throw new ProtocolException("Строка сообщения равна null");
        }
        String normalized = line.endsWith("\r") ? line.substring(0, line.length() - 1) : line;
        if (normalized.isEmpty()) {
            throw new ProtocolException("Пустая строка сообщения");
        }
        return normalized.split(SPLIT, -1);
    }

    private void requireParts(String[] parts, int expected, String type) {
        if (parts.length != expected) {
            throw new ProtocolException("Сообщение " + type + " ожидает " + expected
                    + " частей, получено " + parts.length);
        }
    }

    private String encodeCards(List<CardModel> cards) {
        StringJoiner joiner = new StringJoiner(",");
        for (CardModel card : cards) {
            if (card == null || card.getSuit() == null || card.getValue() == null) {
                throw new ProtocolException("Нельзя закодировать пустую карту");
            }
            joiner.add(card.getSuit() + ":" + card.getValue());
        }
        return joiner.toString();
    }

    private List<CardModel> decodeCards(String encoded) {
        List<CardModel> cards = new ArrayList<>();
        if (encoded.isEmpty()) {
            return cards;
        }
        for (String cardText : encoded.split(",")) {
            String[] card = cardText.split(":", -1);
            if (card.length != 2) {
                throw new ProtocolException("Некорректная карта: " + cardText);
            }
            cards.add(new CardModel(
                    parseEnum(Suit.class, card[0], "suit"),
                    parseEnum(Value.class, card[1], "value")
            ));
        }
        return cards;
    }

    private int parseNonNegative(String value, String field) {
        int result = parseInt(value, field);
        requireNonNegative(result, field);
        return result;
    }

    private int parseInt(String value, String field) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new ProtocolException("Поле " + field + " не является числом: " + value, e);
        }
    }

    private void requireNonNegative(int value, String field) {
        if (value < 0) {
            throw new ProtocolException("Поле " + field + " не может быть отрицательным: " + value);
        }
    }

    private <E extends Enum<E>> E parseEnum(Class<E> type, String value, String field) {
        try {
            return Enum.valueOf(type, value);
        } catch (IllegalArgumentException e) {
            throw new ProtocolException("Недопустимое значение поля " + field + ": " + value, e);
        }
    }

    private void requireSafeText(String value, String field) {
        if (value == null || value.indexOf('|') >= 0 || value.indexOf('\n') >= 0 || value.indexOf('\r') >= 0) {
            throw new ProtocolException("Поле " + field + " содержит недопустимые символы");
        }
    }
}
