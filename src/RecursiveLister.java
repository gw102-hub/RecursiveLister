import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea textArea;
    private JButton startButton;
    private JButton quitButton;
    private JLabel statusLabel;
    private int fileCount;

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 16));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 0));
        bottomPanel.setBorder(new EmptyBorder(5, 0, 0, 0));

        statusLabel = new JLabel("Select a directory to begin.");
        bottomPanel.add(statusLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));

        startButton = new JButton("Start");
        quitButton  = new JButton("Quit");

        startButton.addActionListener(e -> chooseAndList());
        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(mainPanel);
    }

    private void chooseAndList() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select a Directory");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File chosen = chooser.getSelectedFile();
            textArea.setText("");
            fileCount = 0;

            textArea.append("Listing files in: " + chosen.getAbsolutePath() + "\n");
            textArea.append("=".repeat(60) + "\n");

            listFiles(chosen, 0);

            textArea.append("=".repeat(60) + "\n");
            textArea.append("Total files found: " + fileCount + "\n");
            statusLabel.setText("Done — " + fileCount + " file(s) found in: " + chosen.getName());
        }
    }

    private void listFiles(File dir, int depth) {
        File[] contents = dir.listFiles();
        if (contents == null) return;

        String indent = "  ".repeat(depth);

        for (File f : contents) {
            if (f.isDirectory()) {
                textArea.append(indent + "[DIR]  " + f.getName() + "\n");
                listFiles(f, depth + 1);
            } else {
                textArea.append(indent + "       " + f.getName() + "\n");
                fileCount++;
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new RecursiveLister().setVisible(true));
    }
}