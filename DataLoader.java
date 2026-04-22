import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class DataLoader {

    public static HashMap<String, Double> loadFromCSV(String filePath) {
        HashMap<String, Double> data = new HashMap<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;
            reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 6) continue;

                String meet     = parts[0].trim();
                String ageGroup = parts[1].trim();
                String gender   = parts[2].trim();
                String course   = parts[3].trim();
                String event    = parts[4].trim();
                String timeStr  = parts[5].trim();
                String cut      = parts.length >= 7 ? parts[6].trim() : "";

                double timeSeconds = convertToSeconds(timeStr);

                String key = cut.isEmpty()
                    ? meet + "_" + ageGroup + "_" + gender + "_" + course + "_" + event
                    : meet + "_" + ageGroup + "_" + gender + "_" + course + "_" + event + "_" + cut;

                data.put(key, timeSeconds);
            }

            reader.close();
            System.out.println("Loaded " + data.size() + " standards.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return data;
    }

    public static double convertToSeconds(String time) {
        time = time.trim();
        if (time.contains(":")) {
            String[] parts = time.split(":");
            double minutes = Double.parseDouble(parts[0]);
            double seconds = Double.parseDouble(parts[1]);
            return (minutes * 60) + seconds;
        } else {
            return Double.parseDouble(time);
        }
    }
}
    