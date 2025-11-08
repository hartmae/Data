import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class FileSearchApp extends JFrame {
    private Load loader;
    private Search searcher;
    private Return displayer;

    private JTextField searchField;
    private JButton loadButton;
    private JButton searchButton;
    private JButton quitButton;

    public FileSearchApp() {
        loader = new Load();
        searcher = new Search();
        displayer = new Return();

        setTitle("File Search Application");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        buildGUI();
        setVisible(true);
    }

    private void buildGUI() {
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Search String:"));
        searchField = new JTextField(30);
        searchField.setEnabled(false);
        topPanel.add(searchField);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Original File"));
        leftPanel.add(displayer.getOriginalScroll());

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder("Filtered Results"));
        rightPanel.add(displayer.getFilteredScroll());

        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        loadButton = new JButton("Load File");
        loadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadFile();
            }
        });

        searchButton = new JButton("Search File");
        searchButton.setEnabled(false);
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchFile();
            }
        });

        quitButton = new JButton("Quit");
        quitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        bottomPanel.add(loadButton);
        bottomPanel.add(searchButton);
        bottomPanel.add(quitButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void loadFile() {
        if (loader.loadFile(this)) {
            displayer.showOriginal(loader.getLines());
            searchField.setEnabled(true);
            searchButton.setEnabled(true);
            JOptionPane.showMessageDialog(this, "File loaded successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to load file");
        }
    }

    private void searchFile() {
        String searchString = searchField.getText();

        if (searchString.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search string");
            return;
        }

        List<String> results = searcher.searchFile(loader.getFilePath(), searchString);
        displayer.showFiltered(results);
        JOptionPane.showMessageDialog(this, "Found " + results.size() + " matches");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.err.println("Could not set system look and feel: " + e.getMessage());
                }

                new FileSearchApp();
            }
        });
    }
}
