package ru.itis.variaciones.server;

import ru.itis.variaciones.protocol.dto.JoinGame;
import ru.itis.variaciones.protocol.messages.messageType.JoinGameMessage;
import ru.itis.variaciones.protocol.messages.messageType.Message;
import ru.itis.variaciones.protocol.messages.messageType.StartGameMessage;
import ru.itis.variaciones.protocol.messages.messageType.TakeCardMessage;

import java.io.IOException;

public class ClientHandler implements Runnable{
    private final Connection connection;
    private final GameServer server;
    private final GameRoom room;
    private int playerId = -1;

    public ClientHandler(Connection connection, GameServer server, GameRoom room) {
        this.connection = connection;
        this.server = server;
        this.room = room;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Message msg = connection.read();
                if (msg == null) {
                    break;
                }
                if (msg instanceof JoinGameMessage && playerId == -1) {
                    synchronized (room) {
                        playerId = room.enteredToTheRoom();
                        if (playerId == -1) {
                            break;
                        }
                        server.addPlayer(playerId, connection);
                        server.sendTo(playerId, new JoinGameMessage(new JoinGame(room.getPlayers().size())));
                    }
                }
                if (playerId == -1) {
                    continue;
                }
                if (msg instanceof StartGameMessage) {
                    room.startGame(room.getDeckSize());
                }
                if (msg instanceof TakeCardMessage) {
                    room.playCard(playerId);
                }
            }
        } catch (IOException e) {
            System.out.println("Соединение прервалось: " + e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (IOException e) {
                System.out.println("Ошибка при закрытии соединения: " + e.getMessage());
            }
            if (playerId != -1) {
                server.removePlayer(playerId);
                room.leaveRoom(playerId);
            }
        }
    }
}
