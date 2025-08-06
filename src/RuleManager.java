// import org.json.JSONObject;
// import org.json.JSONArray;

// import javax.swing.*;
// import java.io.*;
// import java.util.*;

// public class RuleManager {
//     public static final String RULE_FILE = "rules.json";
//     public static Map<String, List<String>> rules = new HashMap<>();

//     public static void loadRules() {
//         rules.clear();
//         try {
//             String json = new String(java.nio.file.Files.readAllBytes(new File(RULE_FILE).toPath()));
//             JSONObject obj = new JSONObject(json);
//             for (String key : obj.keySet()) {
//                 JSONArray arr = obj.getJSONArray(key);
//                 List<String> list = new ArrayList<>();
//                 for (int i = 0; i < arr.length(); i++) {
//                     list.add(arr.getString(i));
//                 }
//                 rules.put(key, list);
//             }
//         } catch (Exception e) {
//             JOptionPane.showMessageDialog(null, "Failed to load rules: " + e.getMessage());
//         }
//     }

//     public static void saveRulesToFile() {
//         try (FileWriter fw = new FileWriter(RULE_FILE)) {
//             JSONObject obj = new JSONObject();
//             for (String key : rules.keySet()) {
//                 obj.put(key, rules.get(key));
//             }
//             fw.write(obj.toString(4));
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }

//     public static void openEditor(JFrame parent) {
//         loadRules();
//         StringBuilder sb = new StringBuilder();
//         for (String key : rules.keySet()) {
//             sb.append(key).append(": ").append(String.join(", ", rules.get(key))).append("\n");
//         }

//         JTextArea area = new JTextArea(sb.toString(), 20, 40);
//         int result = JOptionPane.showConfirmDialog(parent, new JScrollPane(area), "Edit Rules", JOptionPane.OK_CANCEL_OPTION);
//         if (result == JOptionPane.OK_OPTION) {
//             rules.clear();
//             String[] lines = area.getText().split("\n");
//             for (String line : lines) {
//                 String[] parts = line.split(":");
//                 if (parts.length == 2) {
//                     String cat = parts[0].trim();
//                     String[] keys = parts[1].split(",");
//                     rules.put(cat, new ArrayList<>());
//                     for (String k : keys) {
//                         rules.get(cat).add(k.trim());
//                     }
//                 }
//             }
//             saveRulesToFile();
//         }
//     }
// }

import org.json.JSONArray;
import org.json.JSONObject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Vector;

public class RuleManager {
    public static JSONObject rules = new JSONObject();

    public static void loadRules() {
        try {
            String content = new String(Files.readAllBytes(Paths.get("rules.json")));
            rules = new JSONObject(content);
        } catch (Exception e) {
            rules = new JSONObject();
        }
    }

    public static void saveRulesToFile() {
        try (FileWriter fw = new FileWriter("rules.json")) {
            fw.write(rules.toString(4));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void openEditor(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Edit Categorization Rules", true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(parent);

        String[] columnNames = {"Category", "Extension (comma separated)"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        // Load existing rules into table
        for (String key : rules.keySet()) {
            JSONArray arr = rules.getJSONArray(key);
            String exts = String.join(", ", arr.toList().stream().map(Object::toString).toArray(String[]::new));
            tableModel.addRow(new String[]{key, exts});
        }

        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Buttons
        JButton addRowBtn = new JButton("➕ Add Rule");
        JButton removeRowBtn = new JButton("🗑️ Remove Selected");
        JButton saveBtn = new JButton("💾 Save & Close");

        addRowBtn.addActionListener(e -> tableModel.addRow(new Vector<>()));
        removeRowBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) tableModel.removeRow(row);
        });

        saveBtn.addActionListener(e -> {
            JSONObject newRules = new JSONObject();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String category = (String) tableModel.getValueAt(i, 0);
                String extString = (String) tableModel.getValueAt(i, 1);
                if (category != null && extString != null && !category.trim().isEmpty()) {
                    String[] exts = extString.split(",");
                    JSONArray extArray = new JSONArray();
                    for (String ext : exts) {
                        String trimmed = ext.trim();
                        if (!trimmed.isEmpty()) extArray.put(trimmed);
                    }
                    newRules.put(category.trim(), extArray);
                }
            }
            rules = newRules;
            saveRulesToFile();
            dialog.dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(addRowBtn);
        btnPanel.add(removeRowBtn);
        btnPanel.add(saveBtn);

        dialog.setLayout(new BorderLayout());
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
}
