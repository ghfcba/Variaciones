package ru.itis.variaciones.core.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

import lombok.Getter;
import ru.itis.variaciones.core.services.DeckService;
import ru.itis.variaciones.core.services.GameService;
import ru.itis.variaciones.core.services.UserService;


public class ContextUtil {
    @Getter
    private static Map<String, Object> map = new HashMap<>();

    public void init() {
        DeckService deckService = new DeckService();
        UserService userService = new UserService();
        GameService gameService = new GameService();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        map.put("gameService", gameService);
        map.put("deckService", deckService);
        map.put("userService", userService);
        map.put("scanner", scanner);
        map.put("random", random);
    }
}