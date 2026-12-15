package software.ulpgc.katas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class CsvGameParser {
    private static final String HEADER = "name,genre";
    private static final String SEPARATOR = ",";

    private CsvGameParser() {}

    public static List<Game> parse(InputStream input) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        String line = reader.readLine();
        if (line == null) {
            throw new InvalidGameDataException("El fichero esta vacio", 1);
        }
        if (!line.trim().equals(HEADER)) {
            throw new InvalidGameDataException("Cabecera CSV incorrecta", 1);
        }
        List<Game> games = new ArrayList<>();
        int lineNumber = 1;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            if (line.isBlank()) continue;
            String[] data = line.split(SEPARATOR, -1);
            if (data.length != 2 || data[0].isBlank() || data[1].isBlank()) {
                throw new InvalidGameDataException("Fila invalida en la linea " + lineNumber, lineNumber);
            }
            games.add(new Game(data[0].trim(), data[1].trim()));
        }
        return games;
    }
}