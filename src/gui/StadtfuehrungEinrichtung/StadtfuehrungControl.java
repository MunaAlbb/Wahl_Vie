package gui.StadtfuehrungEinrichtung;

import java.io.IOException;

import business.Stadtfuehrung;
import business.StadtfuehrungModel;
import javafx.stage.Stage;

public class StadtfuehrungControl {

	private StadtfuehrungModel stadtfuehrungModel;
	private StadtfuehrungView stadtfuehrungView;

	public StadtfuehrungControl(Stage PrimaryStage) {
		this.stadtfuehrungModel = StadtfuehrungModel.getInstance();
		this.stadtfuehrungView = new StadtfuehrungView(stadtfuehrungModel, this, PrimaryStage);
	}

	public void nehmeStadtfuehrungAuf() {
		try {
			this.stadtfuehrungModel.setStadtfuehrung(new Stadtfuehrung(stadtfuehrungView.getTxtTitel().getText(),
					Integer.parseInt(stadtfuehrungView.getTxtIdentnummer().getText()),
					stadtfuehrungView.getTxtKurzbeschreibung().getText(),
					Float.parseFloat(stadtfuehrungView.getTxtStartuhrzeit().getText()),
					stadtfuehrungView.getTxtDaten().getText().split(";")));
			stadtfuehrungView.zeigeInformationsfensterAn("Die Stadtfuehrung wurde aufgenommen!");
		} catch (Exception exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	public void leseAusDatei(String typ) {

		try {
			stadtfuehrungModel.leseAusDatei(typ);
			// stadtfuehrungView.zeigeStadtfuehrungenAn();
			// stadtfuehrungView.zeigeInformationsfensterAn("Das Stadtfuehrung wurde
			// gelesen!");
//	               if("csv".equals(typ)){
//	         			BufferedReader ein = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
//	         			String[] zeile = ein.readLine().split(";");
//	         			this.stadtfuehrungModel.setStadtfuehrung( new Stadtfuehrung(
//	         				zeile[0], 
//	         				Integer.parseInt(zeile[1]), 
//	         				zeile[2], 
//	         				Float.parseFloat(zeile[3]), 
//	         				zeile[4].split("_")));
//	         				ein.close();
//	         				stadtfuehrungView.zeigeInformationsfensterAn(
//	         	  	   			"Das Stadtfuehrung wurde gelesen!");
//	         		}
//	          		else{
//	          			stadtfuehrungView.zeigeInformationsfensterAn(
//	   	   				"Noch nicht implementiert!");
//	          		}
		} catch (IOException exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	public void schreibeStadtfuehrungenInCsvDatei() {
		try {

			stadtfuehrungModel.schreibeStadtfuehrungenInCsvDatei();
			stadtfuehrungView.zeigeInformationsfensterAn("Die Stadtfuehrungen wurden gespeichert!");
		} catch (IOException exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			stadtfuehrungView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}
}
