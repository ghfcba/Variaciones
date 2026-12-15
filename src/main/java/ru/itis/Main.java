package ru.itis;

import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.core.services.DeckService;
import ru.itis.variaciones.protocol.MessageCodec;
import ru.itis.variaciones.protocol.dto.DrawCard;
import ru.itis.variaciones.protocol.dto.GameState;
import ru.itis.variaciones.protocol.dto.StartGame;
import ru.itis.variaciones.protocol.messages.messageType.DrawCardMessage;
import ru.itis.variaciones.protocol.messages.messageType.GameStateMessage;
import ru.itis.variaciones.protocol.messages.messageType.StartGameMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MessageCodec codec = new MessageCodec();

        CardModel firstCard = new CardModel(Suit.values()[0], Value.values()[0]);
        CardModel secondCard = new CardModel(Suit.values()[1], Value.values()[1]);
        CardModel thirdCard = new CardModel(Suit.values()[0], Value.values()[2]);
        CardModel fourthCard = new CardModel(Suit.values()[1], Value.values()[3]);

        List<PlayerModel> players = List.of(
                new PlayerModel(1, new ArrayList<>(List.of(firstCard, secondCard))),
                new PlayerModel(2, new ArrayList<>(List.of(thirdCard))),
                new PlayerModel(3, new ArrayList<>(List.of(fourthCard)))
        );

        GameState original = new GameState(players, 25, 7, 2);

        String expectedLine = "GAMESTATE|1/" + cardText(firstCard) + ","
                + cardText(secondCard) + ",!2/" + cardText(thirdCard)
                + ",!3/" + cardText(fourthCard) + ",!|25|7|2";

        String encoded = codec.enCodeGameState(new GameStateMessage(original));
        check("enCodeGameState", expectedLine, encoded);

        // Декодируем ожидаемую строку, чтобы проверить метод независимо от encode.
        GameState decoded = codec.deCodeGameState(expectedLine);

        check("Карт в колоде", 25, decoded.getDeckCount());
        check("Карт в центральной стопке", 7, decoded.getTrumpedCount());
        check("Раунд", 2, decoded.getRound());
        check("Количество игроков", 3, decoded.getPlayers().size());

        for (int i = 0; i < players.size(); i++) {
            PlayerModel expectedPlayer = players.get(i);
            PlayerModel actualPlayer = decoded.getPlayers().get(i);

            String label = "Игрок " + expectedPlayer.getUserId();
            check(label + ", ID", expectedPlayer.getUserId(), actualPlayer.getUserId());
            check(label + ", карты",
                    expectedPlayer.getHand().stream().map(Main::cardText).toList(),
                    actualPlayer.getHand().stream().map(Main::cardText).toList());
        }
    }

    private static String cardText(CardModel card) {
        return card.getSuit().name() + ":" + card.getValue().name();
    }

    private static void check(String label, Object expected, Object actual) {
        if (Objects.equals(expected, actual)) {
            System.out.println("OK — " + label);
        } else {
            System.out.println("FAIL — " + label);
            System.out.println("  Ожидалось [" + expected + "]");
            System.out.println("  Получено  [" + actual + "]");
        }
    }
}