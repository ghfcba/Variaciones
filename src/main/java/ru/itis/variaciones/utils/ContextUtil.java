package ru.itis.variaciones.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

import lombok.Getter;
import ru.itis.variaciones.models.CardModel;
import ru.itis.variaciones.services.DeckService;
import ru.itis.variaciones.services.UserService;

@Getter
public class ContextUtil {
    DeckService deckService = new DeckService();
    UserService userService = new UserService();
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    Map<String, Object> map = new HashMap<>(){{
        put("deckService", deckService);
        put("userService", userService);
        put("scanner", scanner);
        put("random", random);
    }};
}
