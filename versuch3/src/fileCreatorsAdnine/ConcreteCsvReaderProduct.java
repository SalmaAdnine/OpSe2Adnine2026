package fileCreatorsAdnine;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;




public class ConcreteCsvReaderProduct extends ReaderProductAdnine {
	
	    private final BufferedReader ein;

	    public ConcreteCsvReaderProduct() throws IOException {
	        ein = new BufferedReader(new FileReader("Sportverein.csv"));
	    }

	    @Override
	    public String[] leseausDatei() throws IOException {
	        String zeile = ein.readLine();
	        return zeile.split(";");
	    }

	    @Override
	    public void schliesseDatei() throws IOException {
	        ein.close();
	    }
	

	
}
