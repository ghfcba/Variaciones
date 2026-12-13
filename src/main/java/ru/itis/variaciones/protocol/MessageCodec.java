package ru.itis.variaciones.protocol;

import ru.itis.variaciones.protocol.dto.*;
import ru.itis.variaciones.protocol.messages.messageType.*;

public class MessageCodec {
    public String enCode(Message message){
        if (message instanceof DrawCardMessage drawCardMessage) {
            return enCodeDrawCard(drawCardMessage);
        }
        if (message instanceof ErrorMessage errorMessage) {
            return enCodeError(errorMessage);
        }
        if (message instanceof GameStateMessage gameStateMessage) {
            return enCodeGameState(gameStateMessage);
        }
        if (message instanceof HandStateMessage handStateMessage) {
            return enCodeHandState(handStateMessage);
        }
        if (message instanceof JoinGameMessage joinGameMessage) {
            return enCodeJoinGame(joinGameMessage);
        }
        if (message instanceof StartGameMessage startGameMessage) {
            return enCodeStartGame(startGameMessage);
        }
        if (message instanceof TakeCardMessage takeCardMessage) {
            return enCodeTakeCard(takeCardMessage);
        }

    }

    public String enCodeDrawCard(DrawCardMessage message) {

    }

    public String enCodeError(ErrorMessage message) {

    }

    public String enCodeGameState(GameStateMessage message) {

    }

    public String enCodeHandState(HandStateMessage message) {

    }

    public String enCodeJoinGame(JoinGameMessage message) {

    }

    public String enCodeStartGame(StartGameMessage message) {

    }

    public String enCodeTakeCard(TakeCardMessage message) {

    }


    public void deCode(String line) {
        String[] arrayLine = line.split(".");
        if (arrayLine[0].equals("DRAW")) {
            return deCodeDraw(line);
        }
        if (arrayLine[0].equals("ERROR")) {
            return deCodeError(line);
        }
        if (arrayLine[0].equals("ACTION")) {
            return deCodeAction(line);
        }
        if (arrayLine[0].equals("HAND")) {
            return deCodeHand(line);
        }
        if (arrayLine[0].equals("JOIN")) {
            return deCodeJoin(line);
        }
        if (arrayLine[0].equals("START")) {
            return deCodeStart(line);
        }
        if (arrayLine[0].equals("TAKE")) {
            return deCodeTake(line);
        }
    }

    public DrawCard deCodeDraw(String line){

    }
    public DrawCard deCodeError(String line){

    }
    public DrawCard deCodeAction(String line){

    }
    public DrawCard deCodeHand(String line){

    }
    public DrawCard deCodeJoin(String line){

    }
    public DrawCard deCodeStart(String line){

    }
    public DrawCard deCodeTake(String line){

    }

}
