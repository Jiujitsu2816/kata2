package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GameSummaryTest {
    private static final String CSV = """
            name,genre
            Minecraft,Sandbox
            Civilization VI,Strategy
            Stellaris,Strategy
            The Sims 4,Simulation
            """;
    private static final Map<String, Long> EXPECTED =
            Map.of("Sandbox", 1L, "Simulation", 1L, "Strategy", 2L);

    @TempDir Path dir;

    @Test void ficheroCorrecto() throws IOException {
        Path file = Files.writeString(dir.resolve("games.csv"), CSV);
        assertEquals(EXPECTED, GameSummary.calculate(new FileGameLoader(file).load()));
    }

    @Test void recursoDelClasspath() throws IOException {
        assertEquals(EXPECTED, GameSummary.calculate(new ResourceGameLoader("/games.csv").load()));
    }

    @Test void byteArrayInputStream() throws IOException {
        assertEquals(EXPECTED, GameSummary.calculate(new MemoryGameLoader(CSV).load()));
    }

    @Test void escribeEnByteArrayOutputStream() throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Main.run(new MemoryGameLoader(CSV), out);
        assertEquals("Videojuegos por genero:\nSandbox: 1\nSimulation: 1\nStrategy: 2\n",
                out.toString(StandardCharsets.UTF_8));
    }

    @Test void rutaInexistente() {
        IOException e = assertThrows(FileNotFoundException.class,
                () -> new FileGameLoader(dir.resolve("no-existe.csv")).load());
        assertTrue(e.getMessage().startsWith("No se encuentra"));
    }

    @Test void ficheroVacio() throws IOException {
        Path file = Files.writeString(dir.resolve("vacio.csv"), "");
        IOException e = assertThrows(InvalidGameDataException.class, () -> new FileGameLoader(file).load());
        assertEquals("El fichero esta vacio", e.getMessage());
    }

    @Test void filaMalFormada() {
        InvalidGameDataException e = assertThrows(InvalidGameDataException.class,
                () -> new MemoryGameLoader("name,genre\nMinecraft\n").load());
        assertEquals("Fila invalida en la linea 2", e.getMessage());
        assertEquals(2, e.getLineNumber());
    }

    @Test void cabeceraIncorrecta() {
        assertThrows(InvalidGameDataException.class, () -> new MemoryGameLoader("nombre;genero\n").load());
    }

    @Test void lineasEnBlancoSeIgnoran() throws IOException {
        assertEquals(EXPECTED, GameSummary.calculate(new MemoryGameLoader(CSV + "\n\n").load()));
    }

    @Test void otroOrdenMismoResumen() throws IOException {
        String reordenado = """
                name,genre
                The Sims 4,Simulation
                Stellaris,Strategy
                Minecraft,Sandbox
                Civilization VI,Strategy
                """;
        assertEquals(EXPECTED, GameSummary.calculate(new MemoryGameLoader(reordenado).load()));
    }
}