package software.ulpgc.katas;

import java.io.IOException;
import java.util.List;

public interface GameLoader {
    List<Game> load() throws IOException;
}