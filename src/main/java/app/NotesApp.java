import java.awt.*;
import java.io.*;
import javax.swing.*;

public class NotesApp extends JFrame {

    private JTextArea textArea;
    private File currentFile = null;

    public NotesApp() {
        setTitle("Notes App");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        createMenuBar();

        setVisible(true);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem newNoteItem = new JMenuItem("New Note");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As...");
        JMenuItem exitItem = new JMenuItem("Exit");

        newNoteItem.addActionListener(e -> newNote());
        openItem.addActionListener(e -> openNote());
        saveItem.addActionListener(e -> saveNote());
        saveAsItem.addActionListener(e -> saveNoteAs());
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newNoteItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void newNote() {
        textArea.setText("");
        currentFile = null;
        setTitle("Notes App - New Note");
    }

    private void saveNoteAs() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            currentFile = fileChooser.getSelectedFile();
            saveToFile(currentFile);
        }
    }

    private void saveNote() {
        if (currentFile == null) {
            saveNoteAs();
        } else {
            saveToFile(currentFile);
        }
    }

    private void saveToFile(File file) {
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(textArea.getText());
            setTitle("Notes App - " + file.getName());
            JOptionPane.showMessageDialog(this, "Note saved!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file.");
        }
    }

    private void openNote() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            currentFile = fileChooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new 
FileReader(currentFile))) {
                textArea.setText("");
                String line;
                while ((line = br.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                setTitle("Notes App - " + currentFile.getName());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error opening file.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NotesApp());
    }
}
