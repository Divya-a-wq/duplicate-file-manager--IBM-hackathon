// import javax.swing.*;
// import javax.swing.border.EmptyBorder;
// import java.awt.*;
// import java.awt.event.*;
// import java.io.File;
// import java.util.List;
// import java.util.Map;





// public class AppManagerGUI extends JFrame {
//     private JTextField folderField;
//     private JTextArea resultArea;
//     private List<String> duplicates;
//     private Map<String, List<String>> categorized;

//     public AppManagerGUI() {
//         setTitle("Java App Manager");
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setSize(800, 600);
//         setLocationRelativeTo(null);

//         JPanel panel = new JPanel(new BorderLayout(10, 10));
//         panel.setBorder(new EmptyBorder(10, 10, 10, 10));
//         setContentPane(panel);

//         // Top Panel
//         JPanel topPanel = new JPanel(new BorderLayout(5, 5));
//         folderField = new JTextField();
//         JButton browseBtn = new JButton("📁 Browse");
//         JButton scanBtn = new JButton("✅ Scan");

//         topPanel.add(folderField, BorderLayout.CENTER);
//         topPanel.add(browseBtn, BorderLayout.WEST);
//         topPanel.add(scanBtn, BorderLayout.EAST);

//         // Text Area
//         resultArea = new JTextArea();
//         resultArea.setFont(new Font("Consolas", Font.PLAIN, 14));
//         JScrollPane scrollPane = new JScrollPane(resultArea);

//         // Buttons
//         JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
//         JButton deleteBtn = new JButton("🧹 Delete Duplicates");
//         JButton editRulesBtn = new JButton("✏️ Edit Rules");
//         JButton saveReportBtn = new JButton("💾 Save Report");
//         JButton saveRulesBtn = new JButton("📘 Save Rules");

//         buttonPanel.add(deleteBtn);
//         buttonPanel.add(editRulesBtn);
//         buttonPanel.add(saveReportBtn);
//         buttonPanel.add(saveRulesBtn);

//         panel.add(topPanel, BorderLayout.NORTH);
//         panel.add(scrollPane, BorderLayout.CENTER);
//         panel.add(buttonPanel, BorderLayout.SOUTH);

//         // Actions
//         browseBtn.addActionListener(e -> chooseFolder());
//         scanBtn.addActionListener(e -> scanFolder());
//         deleteBtn.addActionListener(e -> deleteDuplicates());
//         editRulesBtn.addActionListener(e -> RuleManager.openEditor(this));
//         saveReportBtn.addActionListener(e -> FileUtils.saveReportToFile(duplicates, categorized));
//         saveRulesBtn.addActionListener(e -> RuleManager.saveRulesToFile());

//         setVisible(true);
//     }

//     private void chooseFolder() {
//         JFileChooser chooser = new JFileChooser();
//         chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
//         int opt = chooser.showOpenDialog(this);
//         if (opt == JFileChooser.APPROVE_OPTION) {
//             File file = chooser.getSelectedFile();
//             folderField.setText(file.getAbsolutePath());
//         }
//     }

//     private void scanFolder() {
//         String path = folderField.getText().trim();
//         if (path.isEmpty()) {
//             JOptionPane.showMessageDialog(this, "Please select a folder.");
//             return;
//         }

//         File folder = new File(path);
//         if (!folder.exists() || !folder.isDirectory()) {
//             JOptionPane.showMessageDialog(this, "Invalid folder.");
//             return;
//         }

//         RuleManager.loadRules();
//         duplicates = FileUtils.findDuplicates(path);
//         categorized = FileUtils.categorizeFiles(path, RuleManager.rules);

//         resultArea.setText(FileUtils.generateReport(duplicates, categorized));
//         FileUtils.saveReportToFile(duplicates, categorized);
//     }

//     private void deleteDuplicates() {
//         if (duplicates == null || duplicates.isEmpty()) {
//             JOptionPane.showMessageDialog(this, "No duplicates to delete.");
//             return;
//         }

//         int confirm = JOptionPane.showConfirmDialog(this, "Delete all duplicates?", "Confirm", JOptionPane.YES_NO_OPTION);
//         if (confirm == JOptionPane.YES_OPTION) {
//             FileUtils.deleteFiles(duplicates);
//             JOptionPane.showMessageDialog(this, "Duplicates deleted.");
//         }
//     }
// }
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.List;
import java.util.Map;

public class AppManagerGUI extends JFrame {
    private JTextField folderField;
    private JTextArea resultArea;
    private List<String> duplicates;
    private Map<String, List<String>> categorized;

    public AppManagerGUI() {
        setTitle("Java App Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(panel);

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        folderField = new JTextField();
        JButton browseBtn = new JButton("📁 Browse");
        JButton scanBtn = new JButton("✅ Scan");

        topPanel.add(folderField, BorderLayout.CENTER);
        topPanel.add(browseBtn, BorderLayout.WEST);
        topPanel.add(scanBtn, BorderLayout.EAST);

        // Text Area
        resultArea = new JTextArea();
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton deleteBtn = new JButton("🧹 Delete Duplicates");
        JButton editRulesBtn = new JButton("✏️ Edit Rules");
        JButton saveReportBtn = new JButton("💾 Save Report");
        JButton saveRulesBtn = new JButton("📘 Save Rules");

        buttonPanel.add(deleteBtn);
        buttonPanel.add(editRulesBtn);
        buttonPanel.add(saveReportBtn);
        buttonPanel.add(saveRulesBtn);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        browseBtn.addActionListener(e -> chooseFolder());
        scanBtn.addActionListener(e -> scanFolder());
        deleteBtn.addActionListener(e -> deleteDuplicates());
        editRulesBtn.addActionListener(e -> RuleManager.openEditor(this));
        saveReportBtn.addActionListener(e -> FileUtils.saveReportToFile(duplicates, categorized));
        saveRulesBtn.addActionListener(e -> RuleManager.saveRulesToFile());

        setVisible(true);
    }

    private void chooseFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int opt = chooser.showOpenDialog(this);
        if (opt == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            folderField.setText(file.getAbsolutePath());
        }
    }

    private void scanFolder() {
        String path = folderField.getText().trim();
        if (path.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a folder.");
            return;
        }

        File folder = new File(path);
        if (!folder.exists() || !folder.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Invalid folder.");
            return;
        }

        RuleManager.loadRules();
        duplicates = FileUtils.findDuplicates(path);
        categorized = FileUtils.categorizeFiles(path, RuleManager.rules);

        resultArea.setText(FileUtils.generateReport(duplicates, categorized));
        FileUtils.saveReportToFile(duplicates, categorized);
    }

    private void deleteDuplicates() {
        if (duplicates == null || duplicates.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No duplicates to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Delete all duplicates?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            FileUtils.deleteFiles(duplicates);
            JOptionPane.showMessageDialog(this, "Duplicates deleted.");
        }
    }

    // ✅ Add this main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppManagerGUI());
    }
}
