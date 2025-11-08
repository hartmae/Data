import javax.swing.*;
import java.util.List;

public class Return {
    private JTextArea originalArea;
    private JTextArea filteredArea;
    private JScrollPane originalScroll;
    private JScrollPane filteredScroll;

    public Return() {
        originalArea = new JTextArea();
        originalArea.setEditable(false);
        originalScroll = new JScrollPane(originalArea);

        filteredArea = new JTextArea();
        filteredArea.setEditable(false);
        filteredScroll = new JScrollPane(filteredArea);
    }

    public JScrollPane getOriginalScroll() {
        return originalScroll;
    }

    public JScrollPane getFilteredScroll() {
        return filteredScroll;
    }

    public void showOriginal(List<String> lines) {
        originalArea.setText(String.join("\n", lines));
    }

    public void showFiltered(List<String> lines) {
        filteredArea.setText(String.join("\n", lines));
    }
}
