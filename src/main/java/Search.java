import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Search {

    public List<String> searchFile(Path filePath, String searchString) {
        try (Stream<String> lines = Files.lines(filePath)) {
            return lines
                .filter(line -> line.contains(searchString))
                .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return List.of();
        }
    }
}
