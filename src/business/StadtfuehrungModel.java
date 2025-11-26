package business;

//import java.io.BufferedReader;
import java.io.BufferedWriter;
//import java.io.FileReader;
import java.io.FileWriter;
//import java.io.IOException;
import java.util.ArrayList;

import fileCreatorsALzao.ConcreteCSVCreator;
import fileCreatorsALzao.ConcreteTXTCreator;
import fileCreatorsALzao.ReaderCreatorAlzao;
import fileCreatorsALzao.ReaderProductAlzao;
import ownUtil.Observable;
import ownUtil.Observer;

public class StadtfuehrungModel implements Observable {
	ArrayList<Observer> liste = new ArrayList<>();
	private Stadtfuehrung stadtfuehrung;
	private static StadtfuehrungModel theInstance;

	private StadtfuehrungModel() {

	}

	public static StadtfuehrungModel getInstance() {
		if (theInstance == null) {
			theInstance = new StadtfuehrungModel();
		}
		return theInstance;
	}

	public Stadtfuehrung getStadtfuehrung() {
		return stadtfuehrung;
	}

	public void setStadtfuehrung(Stadtfuehrung stadtfuehrung) {
		this.stadtfuehrung = stadtfuehrung;
		notifyObserver();
	}

	public void leseAusDatei(String typ) throws Exception {

		ReaderCreatorAlzao creattor = new ConcreteCSVCreator();

		if (typ.equals("csv")) {
			creattor = new ConcreteCSVCreator();

		} else {
			creattor = new ConcreteTXTCreator();
		}

		ReaderProductAlzao reader = creattor.factoryMethod();

		// if("csv".equals(typ)){
		// BufferedReader ein = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
		String[] zeile = reader.leseAusDatei();
		this.stadtfuehrung = new Stadtfuehrung(zeile[0], Integer.parseInt(zeile[1]), zeile[2],
				Float.parseFloat(zeile[3]), zeile[4].split("_"));
		reader.schliesseDatei();

	}

	public void schreibeStadtfuehrungenInCsvDatei() throws Exception {

		BufferedWriter aus = new BufferedWriter(new FileWriter("StadtfuehrungenAusgabe.csv", true));
		aus.write(stadtfuehrung.gibStadtfuehrungZurueck(';'));
		aus.close();

	}

	public void addObserver(Observer obs) {
		liste.add(obs);
	}

	public void removeObserver(Observer obs) {
		liste.remove(obs);

	}

	@Override
	public void notifyObserver() {
		for (Observer observer : liste) {
			observer.update();
		}

	}
}
