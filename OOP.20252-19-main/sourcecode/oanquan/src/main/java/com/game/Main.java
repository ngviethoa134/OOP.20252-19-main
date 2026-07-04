package com.game;

import java.io.IOException;

import com.game.model.Model;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
	private static Stage primaryStage;
	private static Model currentGameModel;

	@Override
	public void start(Stage stage) throws Exception {
		primaryStage = stage;
		// Bắt đầu từ màn hình MainMenu
		setRoot("MainMenu.fxml");
		primaryStage.setTitle("Ô Ăn Quan - UI Test");
		primaryStage.setHeight(500);
		primaryStage.show();
	}

//	public static Model getCurrentModel() {
//		return currentGameModel;
//	}
	
	private static <T> T loadFxmlAndGetController(String fxmlPath) throws IOException {
		FXMLLoader loader = new FXMLLoader(Main.class.getResource(fxmlPath));
		Parent root = loader.load();
		
		if (primaryStage.getScene() == null) {
			primaryStage.setScene(new Scene(root));
		} else {
			primaryStage.getScene().setRoot(root);
		}
		
		return loader.getController();
	}

	// Hàm dùng chung để chuyển đổi màn hình & model injection
	public static void setRoot(String fxmlPath) {
		try {
			if (fxmlPath.equals("PlayerSetName.fxml")) {
				currentGameModel = new Model();
				
				PlayerSetNameController controller = loadFxmlAndGetController(fxmlPath);
				controller.setCurrentModel(currentGameModel);
			} else if (fxmlPath.equals("GameScreen.fxml")) {
				// if (currentGameModel == null) {
				//     currentGameModel = new Model();
				// }
				
				GameScreenController controller = loadFxmlAndGetController(fxmlPath);
				controller.setGameModel(currentGameModel);
				
			 } else if (fxmlPath.equals("GameOverScreen.fxml")) {
	            GameOverScreenController controller = loadFxmlAndGetController(fxmlPath);
				controller.setGameModel(currentGameModel);
				
			} else {
				loadFxmlAndGetController(fxmlPath);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println("Không thể tải file: " + fxmlPath);
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}