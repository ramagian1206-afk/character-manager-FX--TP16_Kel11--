package com.unpri.charactermanager;

import com.unpri.charactermanager.controller.CharacterController;
import com.unpri.charactermanager.model.CharacterManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        CharacterManager manager = new CharacterManager();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/unpri/charactermanager/view/CharacterView.fxml")
        );
        Parent root = loader.load();

        CharacterController controller = loader.getController();
        controller.setManager(manager);

        primaryStage.setTitle("Character Manager v0.7 — JavaFX MVC");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}