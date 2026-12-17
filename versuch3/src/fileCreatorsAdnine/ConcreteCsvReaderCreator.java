package fileCreatorsAdnine;


import java.io.IOException;

public class ConcreteCsvReaderCreator extends ReaderCreatorAdnine {
    
	@Override
    public ReaderProductAdnine factoryMethod() throws IOException {
        return new ConcreteCsvReaderProduct();
    }
}


