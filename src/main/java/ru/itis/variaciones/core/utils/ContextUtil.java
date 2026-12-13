package ru.itis.variaciones.core.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

import ru.itis.variaciones.core.services.DeckService;
import ru.itis.variaciones.core.services.UserService;


public class ContextUtil {



    private static  DeckService deckService = new DeckService();
    private static UserService userService = new UserService();
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    private static Map<String, Object> map = new HashMap<>(){{
        put("deckService", deckService);
        put("userService", userService);
        put("scanner", scanner);
        put("random", random);
    }};

    public static Map<String, Object> getMap() {
        return map;
    }
}
