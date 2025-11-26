package fileCreatorsALzao;

import java.io.BufferedReader;

import java.io.FileReader;

public class ConcreteTXTProduct extends ReaderProductAlzao {

	
	private BufferedReader br;
	
	

	public ConcreteTXTProduct() throws Exception {
		super();
		this.br = new BufferedReader(new  FileReader("Stadtfuehrung.txt"));
	}


	public String[] leseAusDatei() throws Exception {
		
		String [] ergebnisZeile =new String [5];
		String zeile =br.readLine();
		int i=0;
		while(i<ergebnisZeile.length) {
			ergebnisZeile[i]=zeile;
			zeile=br.readLine();
			i++;
		}
		
		
		return ergebnisZeile;
	}


	public void schliesseDatei() throws Exception {
		// TODO Auto-generated method stub
		
		br.close();
	}

}
