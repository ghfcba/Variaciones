package ru.itis;

import ru.itis.variaciones.core.enums.DeckSize;
import ru.itis.variaciones.core.services.GameService;
import ru.itis.variaciones.core.utils.ContextUtil;
import ru.itis.variaciones.protocol.MessageCodec;
import ru.itis.variaciones.protocol.dto.GameState;
import ru.itis.variaciones.protocol.messages.messageType.*;
import ru.itis.variaciones.server.GameRoom;
import ru.itis.variaciones.server.MessageSender;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        new ContextUtil().init();

        // Создаём сервис после того, как DeckService появился в контексте.
        GameService gameService = new GameService();

        List<Message> messages = new ArrayList<>();
        List<Integer> recipients = new ArrayList<>();

        MessageSender sender = new MessageSender() {
            @Override
            public void broadcast(Message message) {
                messages.add(message);
            }

            @Override
            public void sendTo(int playerId, Message message) {
                recipients.add(playerId);
                messages.add(message);
            }
        };

        GameRoom room = new GameRoom(gameService, sender);
        MessageCodec codec = new MessageCodec();

        room.enteredToTheRoom();
        room.enteredToTheRoom();

        JoinGameMessage join = lastMessage(messages, JoinGameMessage.class);
        check(join.getPayload().getPlayersCount() == 2, "В лобби два игрока");

        room.startGame(DeckSize.STANDART);

        GameState start = readState(messages, codec);
        check(start.getCurrentPlayerId() == 1, "Первым ходит игрок 1");
        check(start.getDeckCount() == 36, "На старте в круге 36 карт");

        room.playCard(2);
        lastMessage(messages, ErrorMessage.class);
        System.out.println("OK — игрок 2 получил отказ при ходе вне очереди");

        messages.clear();
        room.playCard(1);

        GameState afterTurn = readState(messages, codec);
        check(afterTurn.getCurrentPlayerId() == 2, "Ход перешёл к игроку 2");
        check(afterTurn.getDeckCount() == 35, "В круге осталось 35 карт");
        check(afterTurn.getTrumpedCount() == 1, "В центре лежит одна карта");
        check(afterTurn.getRound() == 1, "Первый раунд продолжается");
        check(recipients.equals(List.of(1)), "Руку отправили только игроку 1");

        HandStateMessage handMessage = messages.stream()
                .filter(HandStateMessage.class::isInstance)
                .map(HandStateMessage.class::cast)
                .findFirst()
                .orElseThrow(() -> new AssertionError("Нет HandStateMessage"));

        room.leaveRoom(2);
        JoinGameMessage afterLeave = lastMessage(messages, JoinGameMessage.class);
        check(afterLeave.getPayload().getPlayersCount() == 1,
                "После выхода в лобби остался один игрок");

        String handLine = codec.enCode(handMessage);
        HandStateMessage decodedHand = (HandStateMessage) codec.deCode(handLine);
        check(decodedHand.getPayload().getCardsInHand().isEmpty(),
                "Кодек прочитал пустую руку");

        System.out.println("Все проверки прошли");
    }

    private static GameState readState(List<Message> messages, MessageCodec codec) {
        GameStateMessage state = lastMessage(messages, GameStateMessage.class);
        GameStateMessage decoded = (GameStateMessage) codec.deCode(codec.enCode(state));
        return decoded.getPayload();
    }

    private static <T extends Message> T lastMessage(List<Message> messages, Class<T> type) {
        Message last = messages.get(messages.size() - 1);
        if (!type.isInstance(last)) {
            throw new AssertionError("Ожидалось " + type.getSimpleName()
                    + ", пришло " + last.getClass().getSimpleName());
        }
        return type.cast(last);
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
        System.out.println("OK — " + description);
    }
}