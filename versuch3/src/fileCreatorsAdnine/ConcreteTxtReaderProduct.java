package fileCreatorsAdnine;



import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteTxtReaderProduct extends ReaderProductAdnine {
    private final BufferedReader ein;

    public ConcreteTxtReaderProduct() throws IOException {
        ein = new BufferedReader(new FileReader("Sportverein.txt"));
    }

    @Override
    public String[] leseausDatei() throws IOException {
        String[] ergebnisZeile = new String[5];
        String zeile = ein.readLine();
        int i = 0;
        while(i < ergebnisZeile.length) {
        	ergebnisZeile[i] = zeile;
        	zeile = ein.readLine();
        	i++;
        }
        return ergebnisZeile;
    }

    @Override
    public void schliesseDatei() throws IOException {
        ein.close();
    }
}

