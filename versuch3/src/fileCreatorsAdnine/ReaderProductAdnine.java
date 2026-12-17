package fileCreatorsAdnine;

import java.io.IOException;

public abstract class ReaderProductAdnine {
	
	public abstract String[] leseausDatei() throws IOException;
	public abstract void schliesseDatei() throws  IOException;

}
