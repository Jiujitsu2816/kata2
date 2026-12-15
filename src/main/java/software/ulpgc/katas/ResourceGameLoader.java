package software.ulpgc.katas;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class ResourceGameLoader implements GameLoader {
    private final String resource;

    public ResourceGameLoader(String resource) {
        this.resource = resource;
    }

    @Override
    public List<Game> load() throws IOException {
        try (InputStream input = ResourceGameLoader.class.getResourceAsStream(resource)) {
            if (input == null) {
                throw new FileNotFoundException("No se encuentra " + resource.replaceFirst("^/", ""));
            }
            return CsvGameParser.parse(input);
        }
    }
}