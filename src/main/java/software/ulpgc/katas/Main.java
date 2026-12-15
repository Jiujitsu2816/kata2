package software.ulpgc.katas;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    private static final String MEMORY_DATA = """
            name,genre
            Minecraft,Sandbox
            Civilization VI,Strategy
            Stellaris,Strategy
            The Sims 4,Simulation
            """;

    public static void main(String[] args) {
        GameLoader fromFile = args.length > 0
                ? new FileGameLoader(Path.of(args[0]))
                : new ResourceGameLoader("/games.csv");
        try {
            System.out.println("=== DATOS DESDE FICHERO ===");
            ByteArrayOutputStream copy = new ByteArrayOutputStream();
            run(fromFile, copy);
            System.out.print(copy.toString(StandardCharsets.UTF_8));
            Files.write(Path.of("resultado.txt"), copy.toByteArray());

            System.out.println("\n=== DATOS DESDE MEMORIA ===");
            run(new MemoryGameLoader(MEMORY_DATA), System.out);
        } catch (InvalidGameDataException e) {
            System.err.println("ERROR en los datos: " + e.getMessage());
            System.exit(2);
        } catch (IOException e) {
            System.err.println("ERROR: " + e.getMessage());
            System.exit(1);
        }
    }

    static void run(GameLoader loader, OutputStream output) throws IOException {
        GameSummaryWriter.write(output, GameSummary.calculate(loader.load()));
    }
}