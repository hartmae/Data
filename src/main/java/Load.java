import javax.swing.JFileChooser;
import javax.swing.JFrame;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Load {
    private Path filePath;
    private List<String> lines;

    public boolean loadFile(JFrame parent) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(parent);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            filePath = Paths.get(file.getAbsolutePath());

            try {
                lines = Files.readAllLines(filePath);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    public Path getFilePath() {
        return filePath;
    }

    public List<String> getLines() {
        return lines;
    }
}
