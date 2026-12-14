package ru.itis;

import ru.itis.variaciones.core.enums.Suit;
import ru.itis.variaciones.core.enums.Value;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.core.services.DeckService;
import ru.itis.variaciones.protocol.MessageCodec;
import ru.itis.variaciones.protocol.dto.DrawCard;
import ru.itis.variaciones.protocol.dto.StartGame;
import ru.itis.variaciones.protocol.messages.messageType.DrawCardMessage;
import ru.itis.variaciones.protocol.messages.messageType.StartGameMessage;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MessageCodec messageCodec = new MessageCodec();
        List<PlayerModel> players = new ArrayList<>();
        players.add(new PlayerModel(1, new ArrayList<>()));
        players.add(new PlayerModel(2, new ArrayList<>()));
        StartGame startGame = new StartGame(players);
        StartGameMessage startGameMessage = new StartGameMessage(startGame);
        System.out.println(messageCodec.enCodeStartGame(startGameMessage));
        System.out.println(messageCodec.deCodeStart(messageCodec.enCodeStartGame(startGameMessage)));
    }
}