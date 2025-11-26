package gui.Stadt;

import business.StadtfuehrungModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.Observer;

public class StadtView implements Observer {

	private Pane pane = new Pane();
	private Label lblAnzeige = new Label("Anzeige");
	private TextArea txtAnzeige = new TextArea();
	private Button btnAnzeige = new Button("Anzeige");

	private StadtfuehrungModel stadtfuehrungModel;
	private StadtControl stadtControl;

	public StadtView(StadtfuehrungModel stadtfuehrungModel, StadtControl stadtControl, Stage primaryStage) {

		this.stadtfuehrungModel = stadtfuehrungModel;
		this.stadtControl = stadtControl;
		Scene scene = new Scene(this.pane, 700, 340);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Verwaltung von Stadtfuehrungen");
		primaryStage.show();
		this.initKomponenten();
		this.initListener();
		stadtfuehrungModel.addObserver(this);
	}

	private void initKomponenten() {

		Font font = new Font("Arial", 24);

		lblAnzeige.setLayoutX(400);
		lblAnzeige.setLayoutY(40);
		lblAnzeige.setFont(font);
		lblAnzeige.setStyle("-fx-font-weight: bold;");

		pane.getChildren().addAll(lblAnzeige);

		// Textfelder

		txtAnzeige.setEditable(false);
		txtAnzeige.setLayoutX(400);
		txtAnzeige.setLayoutY(90);
		txtAnzeige.setPrefWidth(270);
		txtAnzeige.setPrefHeight(185);
		pane.getChildren().add(txtAnzeige);

		btnAnzeige.setLayoutX(400);
		btnAnzeige.setLayoutY(290);
		pane.getChildren().addAll(btnAnzeige);

	}

	public void initListener() {

		btnAnzeige.setOnAction(new EventHandler<ActionEvent>() {
			@Override
			public void handle(ActionEvent e) {
				update();
			}
		});

	}

	public void update() {
		if (this.stadtfuehrungModel.getStadtfuehrung() != null) {
			txtAnzeige.setText(this.stadtfuehrungModel.getStadtfuehrung().gibStadtfuehrungZurueck(' '));
		} else {
			zeigeInformationsfensterAn("Bisher wurde keine Stadtfuehrung aufgenommen!");
		}
	}

	public void zeigeInformationsfensterAn(String meldung) {
		new MeldungsfensterAnzeiger(AlertType.INFORMATION, "Information", meldung).zeigeMeldungsfensterAn();
	}

}
