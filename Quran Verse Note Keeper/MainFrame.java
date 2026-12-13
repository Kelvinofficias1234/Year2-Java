import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class MainFrame extends JFrame {
    private final String currentUser;
    private final VerseManager verseManager;

    private final JTextField surahField;
    private final JTextField verseNumberField;
    private final JTextField searchField;
    private final JTextField deleteIdField;
    private final JTextArea verseTextArea;
    private final JTextArea reflectionArea;
    private final JTextArea displayArea;

    private final JButton addButton;
    private final JButton saveReflectionButton;
    private final JButton searchButton;
    private final JButton showAllButton;
    private final JButton deleteButton;
    private final JButton logoutButton;
    private final JButton exitButton;

    public MainFrame(String username) {
        this.currentUser = username;
        this.verseManager = new VerseManager();

        setTitle("Quran Verse Note Keeper - Logged in as: " + currentUser);
        setSize(820, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top header bar
        JPanel topBar = new JPanel(new BorderLayout(10, 5));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 12, 0, 12));

        JLabel welcomeLabel = new JLabel("Quran Verse Note Keeper  |  User: " + currentUser);
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        topBar.add(welcomeLabel, BorderLayout.WEST);

        JPanel sessionButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        logoutButton = new JButton("Logout");
        exitButton = new JButton("Exit");
        sessionButtons.add(logoutButton);
        sessionButtons.add(exitButton);
        topBar.add(sessionButtons, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // Left / Input panel
        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add / Update Verse & Reflection"));
        inputPanel.setPreferredSize(new Dimension(340, 0));

        JPanel metaPanel = new JPanel(new GridLayout(2, 2, 6, 6));
        metaPanel.add(new JLabel("Surah Name:"));
        surahField = new JTextField();
        metaPanel.add(surahField);

        metaPanel.add(new JLabel("Verse Number:"));
        verseNumberField = new JTextField();
        metaPanel.add(verseNumberField);

        inputPanel.add(metaPanel, BorderLayout.NORTH);

        JPanel textAreasPanel = new JPanel(new GridLayout(2, 1, 8, 8));

        JPanel verseBox = new JPanel(new BorderLayout(4, 4));
        verseBox.add(new JLabel("Verse Text / Translation:"), BorderLayout.NORTH);
        verseTextArea = new JTextArea(4, 20);
        verseTextArea.setLineWrap(true);
        verseTextArea.setWrapStyleWord(true);
        verseBox.add(new JScrollPane(verseTextArea), BorderLayout.CENTER);

        JPanel reflectionBox = new JPanel(new BorderLayout(4, 4));
        reflectionBox.add(new JLabel("Personal Reflection:"), BorderLayout.NORTH);
        reflectionArea = new JTextArea(4, 20);
        reflectionArea.setLineWrap(true);
        reflectionArea.setWrapStyleWord(true);
        reflectionBox.add(new JScrollPane(reflectionArea), BorderLayout.CENTER);

        textAreasPanel.add(verseBox);
        textAreasPanel.add(reflectionBox);
        inputPanel.add(textAreasPanel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new GridLayout(2, 1, 6, 6));
        addButton = new JButton("Add Verse");
        saveReflectionButton = new JButton("Save Reflection for ID");
        actionPanel.add(addButton);
        actionPanel.add(saveReflectionButton);
        inputPanel.add(actionPanel, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.WEST);

        // Center / Display & Search / Delete panel
        JPanel rightPanel = new JPanel(new BorderLayout(8, 8));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Saved Verses"));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        searchPanel.add(new JLabel("Search (Surah/Keyword):"));
        searchField = new JTextField(16);
        searchButton = new JButton("Search");
        showAllButton = new JButton("Show All");
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);
        rightPanel.add(searchPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);
        displayArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        rightPanel.add(new JScrollPane(displayArea), BorderLayout.CENTER);

        JPanel deletePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        deletePanel.add(new JLabel("Verse ID:"));
        deleteIdField = new JTextField(6);
        deleteButton = new JButton("Delete Verse");
        deletePanel.add(deleteIdField);
        deletePanel.add(deleteButton);
        rightPanel.add(deletePanel, BorderLayout.SOUTH);

        add(rightPanel, BorderLayout.CENTER);

        wireEvents();
        refreshDisplay(verseManager.getAllVerses());
    }

    private void wireEvents() {
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddVerse();
            }
        });

        saveReflectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSaveReflection();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<QuranVerse> matches = verseManager.searchVerses(searchField.getText());
                refreshDisplay(matches);
            }
        });

        showAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                refreshDisplay(verseManager.getAllVerses());
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleDeleteVerse();
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.invokeLater(() -> {
                    LoginFrame loginFrame = new LoginFrame();
                    loginFrame.setVisible(true);
                });
                dispose();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void handleAddVerse() {
        String surah = surahField.getText().trim();
        String verseNum = verseNumberField.getText().trim();
        String verseText = verseTextArea.getText().trim();
        String reflection = reflectionArea.getText().trim();

        if (surah.isEmpty() || verseNum.isEmpty() || verseText.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Surah name, verse number, and verse text.",
                    "Missing Fields",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            verseManager.addVerse(surah, verseNum, verseText, reflection);
            surahField.setText("");
            verseNumberField.setText("");
            verseTextArea.setText("");
            reflectionArea.setText("");
            refreshDisplay(verseManager.getAllVerses());
            JOptionPane.showMessageDialog(this, "Verse saved to verses.txt.");
        } catch (IOException ex) {
            showError("Failed to save verse: " + ex.getMessage());
        }
    }

    private void handleSaveReflection() {
        String idRaw = deleteIdField.getText().trim();
        if (idRaw.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter the target Verse ID in the 'Verse ID' box below.",
                    "Verse ID Required",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            int id = Integer.parseInt(idRaw);
            String newReflection = reflectionArea.getText().trim();
            boolean updated = verseManager.updateReflection(id, newReflection);
            if (updated) {
                reflectionArea.setText("");
                refreshDisplay(verseManager.getAllVerses());
                JOptionPane.showMessageDialog(this, "Reflection updated for Verse ID " + id + ".");
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No verse found with ID " + id + ".",
                        "Not Found",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verse ID must be a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            showError("Failed to update reflection: " + ex.getMessage());
        }
    }

    private void handleDeleteVerse() {
        String idRaw = deleteIdField.getText().trim();
        if (idRaw.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a Verse ID to delete.",
                    "Missing ID",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            int id = Integer.parseInt(idRaw);
            verseManager.deleteFromFile(id);
            deleteIdField.setText("");
            refreshDisplay(verseManager.getAllVerses());
            JOptionPane.showMessageDialog(this, "Deleted Verse ID " + id + " and updated verses.txt.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verse ID must be a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            showError("Failed to delete verse: " + ex.getMessage());
        }
    }

    private void refreshDisplay(List<QuranVerse> list) {
        StringBuilder sb = new StringBuilder();
        if (list.isEmpty()) {
            sb.append("No matching verses found.");
        } else {
            for (Note note : list) {
                sb.append(note.displayDetails()).append("\n\n");
            }
        }
        displayArea.setText(sb.toString());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "File Error", JOptionPane.ERROR_MESSAGE);
    }
}