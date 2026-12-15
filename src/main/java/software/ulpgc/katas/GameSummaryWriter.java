package software.ulpgc.katas;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;

public final class GameSummaryWriter {
    private GameSummaryWriter() {}

    public static void write(OutputStream output, Map<String, Long> summary) throws IOException {
        StringBuilder text = new StringBuilder("Videojuegos por genero:\n");
        new TreeMap<>(summary).forEach((genre, count) ->
                text.append(genre).append(": ").append(count).append("\n"));
        output.write(text.toString().getBytes(StandardCharsets.UTF_8));
        output.flush();
    }
}