package fileCreatorsALzao;


import java.io.BufferedReader;
import java.io.FileReader;

public class ConcreteCSVProduct extends ReaderProductAlzao {

	
	
	
	private BufferedReader br;
	
	
	
	public ConcreteCSVProduct() throws Exception {
		super();
		this.br = new BufferedReader(new FileReader("Stadtfuehrung.csv"));
	}


	public String[] leseAusDatei() throws Exception {
		 
		String [] zeile= br.readLine().split(";");
		
		return zeile;
	}

	
	public void schliesseDatei() throws Exception {
		
//		if(br != null) {
			br.close();
//		}
		
	}

}
