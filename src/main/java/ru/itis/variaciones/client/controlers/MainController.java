package ru.itis.variaciones.client.controlers;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import ru.itis.variaciones.server.GameRoom;

public class MainController {
    @FXML
    private Button startButton;
    @FXML private StackPane root;
    @FXML private VBox menuContent;
    @FXML private VBox menuButtons;
    @FXML private ActionEvent actionEvent;


    @FXML
    public void initialize() {
        menuContent.prefWidthProperty().bind(root.widthProperty().multiply(0.42));

        menuButtons.getChildren().forEach(node -> {
            if (node instanceof Button button) {
                button.prefWidthProperty().bind(menuContent.widthProperty().multiply(0.88));
                button.prefHeightProperty().bind(root.heightProperty().multiply(0.065));
            }
        });
    }

    @FXML
    public void createRoom() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/lobby.fxml"));
        GameRoom room = new GameRoom();
        room.enteredToTheRoom();
    }

     @FXML
    public void showConnect() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/connect.fxml"));
    }

    @FXML
    public void startGame() {
        GameRoom room = new GameRoom();
        room.startGame();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/table.fxml"));
    }

    @FXML
    public void showMenu() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));

    }

    @FXML
    public void joinRoom() {
        GameRoom room = new GameRoom();
        room.enteredToTheRoom();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/lobby.fxml"));
    }
    public void leaveTable() {
        GameRoom room = new GameRoom();
        room.leaveRoom();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));

    }
    @FXML
    public void playTurn() {
        GameRoom room = new GameRoom();
        room.playCard();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));

    }
    @FXML
    public void quitGame() {
        Platform.exit();
    }

}
