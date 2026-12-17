package ru.itis.variaciones.server;

import ru.itis.variaciones.protocol.messages.messageType.Message;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GameServer implements MessageSender{
    private final Map<Integer, Connection> connections = new ConcurrentHashMap<>();

    public void addPlayer(int playerId, Connection connection) {
        connections.put(playerId, connection);
    }
    public void removePlayer(int playerId) {
        connections.remove(playerId);
    }
    @Override
    public void broadcast(Message message) {
        for (int playerId : connections.keySet()) {
            sendTo(playerId, message);
        }
    }
    @Override
    public void sendTo(int playerId, Message message) {
        Connection connection = connections.get(playerId);
        if (connection == null) {
            return;
        }
        try {
            connection.write(message);
        } catch (IOException e) {
            System.out.println("Не удалось отправить сообщение игроку " + playerId);
            try {
                connection.close();
            } catch (IOException closeError) {
                System.out.println(closeError.getMessage());
            }
        }
    }
}
