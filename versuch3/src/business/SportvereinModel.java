package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.util.HashSet;
import java.util.Set;
import ownUtil.ObserverVonAdnine;
import ownUtil.ObservableVonAdnine;


import fileCreatorsAdnine.ConcreteCsvReaderCreator;
import fileCreatorsAdnine.ConcreteTxtReaderCreator;
import fileCreatorsAdnine.ReaderCreatorAdnine;
import fileCreatorsAdnine.ReaderProductAdnine;

public class SportvereinModel implements ObservableVonAdnine{
 
	 private Sportverein sportverein;
	 private static SportvereinModel theInstance;
	 private final Set<ObserverVonAdnine> observers = new HashSet<>();
	 
	 private SportvereinModel() {
		 
	 }
	 
	 public static SportvereinModel getInstance() {
		 
		 if (theInstance == null) {
			 theInstance = new SportvereinModel();
		 }
		 return theInstance;
		 
	 }
	 
	 
	 
	 
	 @Override
	public void addObserverVonAdnine(ObserverVonAdnine obs) {
		observers.add(obs);
		
	}

	 @Override
	 public void removeObserverVonAdnine(ObserverVonAdnine obs) {
		observers.remove(obs);
		
	 }

	 @Override
	 public void notifyObserversVonAdnine() {
		 for (ObserverVonAdnine obs : observers) {
			 obs.update();
		 }
		
		
	 }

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

	        setSportverein (new Sportverein(
	            felder[0], felder[1],
	            Integer.parseInt(felder[2].trim()),
	            Integer.parseInt(felder[3].trim()),
	            felder[4].split("_", -1)
	        ));
	        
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
		 notifyObserversVonAdnine();
	 }
	 
}
