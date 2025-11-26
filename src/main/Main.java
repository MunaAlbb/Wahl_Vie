package main;

import gui.Stadt.StadtControl;
import gui.StadtfuehrungEinrichtung.StadtfuehrungControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

	@Override
	public void start(Stage primaryStage) {

		new StadtfuehrungControl(primaryStage);
		Stage fensterStadtfuehrung = new Stage();
		new StadtControl(fensterStadtfuehrung);
	}

	public static void main(String[] args) {
		launch(args);
	}
}
