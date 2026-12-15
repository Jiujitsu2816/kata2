package software.ulpgc.katas;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MemoryGameLoader implements GameLoader {
    private final String csv;

    public MemoryGameLoader(String csv) {
        this.csv = csv;
    }

    @Override
    public List<Game> load() throws IOException {
        return CsvGameParser.parse(new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8)));
    }
}