package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsAdnine.ConcreteCsvReaderCreator;
import fileCreatorsAdnine.ConcreteTxtReaderCreator;
import fileCreatorsAdnine.ReaderCreatorAdnine;
import fileCreatorsAdnine.ReaderProductAdnine;

public class SportvereinModel {
 
	 private Sportverein sportverein;
	 
	 
	 public void leseAusDatei(String typ) throws IOException {
	        ReaderCreatorAdnine creator;
	        if ("csv".equals(typ)) {
	            creator = new ConcreteCsvReaderCreator();
	        } else {
	            creator = new ConcreteTxtReaderCreator();
	        }
	        
	        ReaderProductAdnine reader = creator.factoryMethod();
	        String[] felder;
	        try {
	            felder = reader.leseausDatei();
	        } finally {
	            reader.schliesseDatei();
	        }

	        this.sportverein = new Sportverein(
	            felder[0], felder[1],
	            Integer.parseInt(felder[2].trim()),
	            Integer.parseInt(felder[3].trim()),
	            felder[4].split("_", -1)
	        );
	    }
	 public void schreibeSportvereineInCsvDatei() throws IOException {
		    BufferedWriter aus = new BufferedWriter(
		        new FileWriter("SportvereineAusgabe.csv", true));

		    aus.write(
		        sportverein.getName() + ";"
		        + sportverein.getOrt() + ";"
		        + sportverein.getAnzahlMitglieder() + ";"
		        + sportverein.getAnzahlEhemaligerMitglieder() + ";"
		        + sportverein.getSportartenAlsString('_')
		    );

		    aus.newLine();
		    aus.close();
		}
	 public Sportverein getSportverein() {
		 return sportverein;
	 }
	 public void setSportverein(Sportverein sportverein) {
		 this.sportverein = sportverein;
	 }
	 
}
