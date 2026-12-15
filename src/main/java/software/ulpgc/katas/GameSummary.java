package software.ulpgc.katas;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public final class GameSummary {
    private GameSummary() {}

    public static Map<String, Long> calculate(List<Game> games) {
        return games.stream()
                .collect(Collectors.groupingBy(Game::genre, TreeMap::new, Collectors.counting()));
    }
}