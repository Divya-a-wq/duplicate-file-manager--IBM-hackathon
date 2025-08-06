import org.json.JSONArray;
import org.json.JSONObject;
import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

public class FileUtils {

    public static List<String> findDuplicates(String directoryPath) {
        Map<String, String> hashToFile = new HashMap<>();
        List<String> duplicates = new ArrayList<>();

        try {
            Files.walk(Paths.get(directoryPath))
                .filter(Files::isRegularFile)
                .forEach(path -> {
                    try {
                        String hash = computeSHA256(path.toFile());
                        if (hashToFile.containsKey(hash)) {
                            duplicates.add(path.toString());
                        } else {
                            hashToFile.put(hash, path.toString());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });
        } catch (IOException e) {
            e.printStackTrace();
        }

        return duplicates;
    }

    public static Map<String, List<String>> categorizeFiles(String directoryPath, JSONObject rulesJson) {
        Map<String, List<String>> categorized = new HashMap<>();

        try {
            Files.walk(Paths.get(directoryPath))
                .filter(Files::isRegularFile)
                .forEach(path -> {
                    String fileName = path.getFileName().toString().toLowerCase();

                    for (String category : rulesJson.keySet()) {
                        JSONArray exts = rulesJson.getJSONArray(category);
                        for (int i = 0; i < exts.length(); i++) {
                            String ext = exts.getString(i).toLowerCase();
                            if (fileName.endsWith(ext)) {
                                categorized.computeIfAbsent(category, k -> new ArrayList<>()).add(path.toString());
                                return;
                            }
                        }
                    }
                });
        } catch (IOException e) {
            e.printStackTrace();
        }

        return categorized;
    }

    public static void deleteFiles(List<String> filePaths) {
        for (String path : filePaths) {
            try {
                Files.deleteIfExists(Paths.get(path));
            } catch (IOException e) {
                System.err.println("Failed to delete: " + path);
                e.printStackTrace();
            }
        }
    }

    public static void saveReportToFile(List<String> duplicates, Map<String, List<String>> categorized) {
        StringBuilder sb = new StringBuilder();
        sb.append("🔁 Duplicates Found:\n");
        for (String dup : duplicates) {
            sb.append(" - ").append(dup).append("\n");
        }

        sb.append("\n📂 Categorized Files:\n");
        for (Map.Entry<String, List<String>> entry : categorized.entrySet()) {
            sb.append("[").append(entry.getKey()).append("]\n");
            for (String file : entry.getValue()) {
                sb.append(" - ").append(file).append("\n");
            }
        }

        try {
            Files.write(Paths.get("report.txt"), sb.toString().getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String generateReport(List<String> duplicates, Map<String, List<String>> categorized) {
        StringBuilder sb = new StringBuilder();
        sb.append("🔁 Duplicates Found:\n");
        for (String dup : duplicates) {
            sb.append(" - ").append(dup).append("\n");
        }

        sb.append("\n📂 Categorized Files:\n");
        for (Map.Entry<String, List<String>> entry : categorized.entrySet()) {
            sb.append("[").append(entry.getKey()).append("]\n");
            for (String file : entry.getValue()) {
                sb.append(" - ").append(file).append("\n");
            }
        }

        return sb.toString();
    }

    private static String computeSHA256(File file) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        InputStream fis = new FileInputStream(file);
        byte[] byteArray = new byte[1024];
        int bytesCount;

        while ((bytesCount = fis.read(byteArray)) != -1) {
            digest.update(byteArray, 0, bytesCount);
        }

        fis.close();

        byte[] bytes = digest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }
}

