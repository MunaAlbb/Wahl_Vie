package gui.Stadt;

import business.StadtfuehrungModel;
import javafx.stage.Stage;

public class StadtControl {

	private StadtfuehrungModel stadtfuehrungModel;
	private StadtView stadtView;

	public StadtControl(Stage PrimaryStage) {
		this.stadtfuehrungModel = StadtfuehrungModel.getInstance();
		this.stadtView = new StadtView(stadtfuehrungModel, this, PrimaryStage);

	}
}
