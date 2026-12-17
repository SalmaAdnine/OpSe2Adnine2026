package fileCreatorsAdnine;

import java.io.IOException;

public class ConcreteTxtReaderCreator extends ReaderCreatorAdnine {
    @Override
    public ReaderProductAdnine factoryMethod() throws IOException {
        return new ConcreteTxtReaderProduct();
    }
}

