package ru.itis.variaciones.server;

import lombok.Getter;
import ru.itis.variaciones.core.enums.DeckSize;
import ru.itis.variaciones.core.models.DeckModel;
import ru.itis.variaciones.core.models.PlayerModel;
import ru.itis.variaciones.core.services.DeckService;
import ru.itis.variaciones.core.services.GameService;
import ru.itis.variaciones.core.utils.ContextUtil;
import ru.itis.variaciones.protocol.dto.*;
import ru.itis.variaciones.protocol.messages.messageType.*;

import java.util.ArrayList;
import java.util.List;

@Getter
public class GameRoom {
    private DeckModel deck = new DeckModel(0, new ArrayList<>());
    private DeckModel trump = new DeckModel(0, new ArrayList<>());
    private final List<PlayerModel> players = new ArrayList<>();
    private int round;
    private DeckSize deckSize;
    ContextUtil contextUtil = new ContextUtil();
    DeckService deckService = (DeckService) ContextUtil.getMap().get("deckService");
    GameService gameService = (GameService) ContextUtil.getMap().get("gameService");
    private MessageSender sender;
    private boolean gameStarted = false;
    private int nextPlayerId = 1;
    private int currentPlayerIndex = 0;

    public GameRoom(GameService gameService, MessageSender sender) {
        this.gameService = gameService;
        this.sender = sender;
    }

//методы гейрум под ситуэцшн
    public synchronized int enteredToTheRoom(){
        if (players.size() > 3) {
            sendError("Нет места в лобби!!! КЫШ");
            return -1;
        }
        int playerId = nextPlayerId++;
        players.add(new PlayerModel(playerId, new ArrayList<>()));
        sender.broadcast(new JoinGameMessage(new JoinGame(players.size())));
        return playerId;
    }

    public synchronized void startGame(DeckSize deckSize){
        if (players.size() < 2 || players.size() > 4) {
            sendError("Неверное количество игроков -_-");
            return;
        }
        if (gameStarted) {
            return;
        }
        if (deckSize == null) {
            return;
        }
        if (deckSize.equals(DeckSize.STANDART)) {
            deck = deckService.generateDeckStandard();
        }
        if (deckSize.equals(DeckSize.EXTENDED)) {
            deck = deckService.generateDeckExtended();
        }
        deckService.shuffleDeck(deck);
        trump = deckService.createTrumpDeck();
        currentPlayerIndex = 0;
        round = 1;
        gameStarted = true;
        sender.broadcast(new StartGameMessage(new StartGame(deckSize, players)));
        broadcastGameState();
    }

    public synchronized void playCard(int playerId) {
        if (!gameStarted) {
            sendError("Игра не началась");
            return;
        }

        PlayerModel player = players.get(currentPlayerIndex);

        if (player.getUserId() != playerId) {
            sendError("Руки под стол, не твой ход чмо");
            return;
        }

        boolean handWasEmpty = player.getHand().isEmpty();
        gameService.oneTurn(player, deck, trump);

        if (handWasEmpty && !player.getHand().isEmpty()) {
            TakeCard payload = new TakeCard(
                    new ArrayList<>(player.getHand()),
                    player.getUserId()
            );
            sender.sendTo(player.getUserId(), new TakeCardMessage(payload));
        }
        sendHandState(player);
        currentPlayerIndex++;
        if (currentPlayerIndex == players.size()) {
            currentPlayerIndex = 0;
            if (deck.getCards().isEmpty()) {
                List<PlayerModel> winners = gameService.checkGameResult(players);
                if (winners != null) {
                    finishGame(winners);
                    return;
                }
            }
            round++;
        }
        broadcastGameState();
    }

    private void sendHandState(PlayerModel player) {
        HandState state = new HandState(
                player.getUserId(),
                new ArrayList<>(player.getHand())
        );
        sender.sendTo(player.getUserId(), new HandStateMessage(state));
    }

    public synchronized void leaveRoom(int playerId) {
        boolean removed = players.removeIf(player -> player.getUserId() == playerId);
        if (!removed) {
            return;
        }

        if (gameStarted) {
            gameStarted = false;
            players.forEach(player -> player.getHand().clear());
            sendError("Игрок вышел. Партия остановлена.");
        }

        sender.broadcast(new JoinGameMessage(new JoinGame(players.size())));
    }

    private void finishGame(List<PlayerModel> winners) {
        gameStarted = false;
        sender.broadcast(new GameOverMessage(new GameOver(new ArrayList<>(winners))));
        players.forEach(player -> player.getHand().clear());
    }

    private void broadcastGameState() {
        List<PlayerModel> publicPlayers = new ArrayList<>();

        for (PlayerModel player : players) {
            publicPlayers.add(new PlayerModel(player.getUserId(), new ArrayList<>()));
        }

        int currentPlayerId = players.get(currentPlayerIndex).getUserId();
        GameState state = new GameState(publicPlayers, deck.getCards().size(), trump.getCards().size(), round, currentPlayerId);
        sender.broadcast(new GameStateMessage(state));
    }

    public synchronized void sendError(String error) {
        sender.broadcast(new ErrorMessage(new ErrorState(error)));
    }

}
