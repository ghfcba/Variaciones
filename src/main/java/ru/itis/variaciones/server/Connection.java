package ru.itis.variaciones.server;

import ru.itis.variaciones.protocol.MessageCodec;
import ru.itis.variaciones.protocol.ProtocolException;
import ru.itis.variaciones.protocol.messages.messageType.Message;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Connection implements Closeable {
    private final MessageCodec messageCodec = new MessageCodec();
    private final BufferedReader reader;
    private final OutputStreamWriter writer;
    private final Socket socket;

    public Connection(Socket socket) throws IOException {
        this.socket = socket;
        this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        this.writer = new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8);
    }

    public Message read() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return null;
        }
        try {
            return messageCodec.deCode(line);
        } catch (ProtocolException e) {
            throw new IOException("Некорректное сообщение: " + e.getMessage(), e);
        }
    }

    public synchronized void write(Message msg) throws IOException {
        String encoded;
        try {
            encoded = messageCodec.enCode(msg);
        } catch (ProtocolException e) {
            throw new IOException("Не удалось закодировать сообщение: " + e.getMessage(), e);
        }
        writer.write(encoded);
        writer.write('\n');
        writer.flush();
    }

    @Override
    public void close() throws IOException {
        writer.close();
        reader.close();
        socket.close();
    }
}
