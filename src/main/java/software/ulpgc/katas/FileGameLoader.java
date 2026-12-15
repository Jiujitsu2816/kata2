package software.ulpgc.katas;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileGameLoader implements GameLoader {
    private final Path path;

    public FileGameLoader(Path path) {
        this.path = path;
    }

    @Override
    public List<Game> load() throws IOException {
        if (!Files.isRegularFile(path)) {
            throw new FileNotFoundException("No se encuentra " + path);
        }
        try (InputStream input = Files.newInputStream(path)) {
            return CsvGameParser.parse(input);
        }
    }
}