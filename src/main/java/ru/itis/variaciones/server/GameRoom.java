package ru.itis.variaciones.server;

import ru.itis.variaciones.core.models.CardModel;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.core.services.DeckService;
import ru.itis.variaciones.core.services.GameService;
import ru.itis.variaciones.core.utils.ContextUtil;
import ru.itis.variaciones.protocol.dto.ErrorState;
import ru.itis.variaciones.protocol.dto.StartGame;
import ru.itis.variaciones.protocol.dto.TakeCard;
import ru.itis.variaciones.protocol.messages.messageType.ErrorMessage;
import ru.itis.variaciones.protocol.messages.messageType.StartGameMessage;
import ru.itis.variaciones.protocol.messages.messageType.TakeCardMessage;

import java.util.ArrayList;
import java.util.List;

public class GameRoom {
    private DeckModel deck = new DeckModel(0, new ArrayList<>());
    private DeckModel trump = new DeckModel(0, new ArrayList<>());
    private final List<PlayerModel> players = new ArrayList<>();
    private int round;
    private int currentPlayerIndex;
    private DeckSize deckSize;
    ContextUtil contextUtil = new ContextUtil();
    DeckService deckService = ContextUtil.getMap().get("deckService");
    GameService gameService = ContextUtil.getMap().get("gameService");
    private MessageSender sender;

    public GameRoom(GameService gameService, MessageSender sender) {
        this.gameService = gameService;
        this.sender = sender;
    }

//методы гейрум под ситуэцшн
    //зашел в лобби
    public synchronized void enteredToTheRoom(){
        if (players.size() > 3) {
            sendError("Нет места в лобби!!! КЫШ");
        }
        players.add(new PlayerModel(players.size()+1, new ArrayList<>()));
    }
    public synchronized void startGame(){
        if (players.size() < 2 || players.size() > 4) {
            sendError("Неверное количество игроков -_-");
        }
        if (deckSize.equals(DeckSize.STANDART)) {
            deck = deckService.generateDeckStandard();
        }
        if (deckSize.equals(DeckSize.EXTENDED)) {
            deck = deckService.generateDeckExtended();
        }
        deckService.shuffleDeck(deck);
        sender.broadcast(new StartGameMessage(new StartGame(deckSize, players)));
    }
    public synchronized void playCard(int currentPlayerIndex) {
        if (deck.getCards().size() <= 0) {
            sendError("В колоде не осталось карт!!!");
        }
        if (players.get(currentPlayerIndex).getHand().size() > 0) {
            gameService.handTurn();
        } else {

        }
        gameService.oneTurn(players.get(currentPlayerIndex), deck, trump);
        sender.broadcast(new TakeCardMessage(new TakeCard(deck.getCards(), players.get(currentPlayerIndex).getUserId())));
    }
    //сходить картой хенда
    //выбрал карту из хенд
    //вышел из игры
    //

    public synchronized void sendError(String error) {
        sender.broadcast(new ErrorMessage(new ErrorState(error)));
    }

}
