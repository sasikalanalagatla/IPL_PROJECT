package scenarios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class MatchesPerYearCounter {
    public static void matchesPerYearCount(String file) {
        Map<String, Integer> matchesPerYear = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length > 1) {
                    String year = values[1];
                    matchesPerYear.put(year, matchesPerYear.getOrDefault(year, 0) + 1);
                }
            }
        } catch (IOException e) {
           System.out.println(e.getMessage());
        }
        for (Map.Entry<String, Integer> entry : matchesPerYear.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
