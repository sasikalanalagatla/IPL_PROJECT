package scenarios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ExtraRunsconceded {
    public static void extraRuns(String matchesFile, String deliveriesFile){
        Map<String,Integer> extraRuns = new HashMap<>();
        try(BufferedReader br = new BufferedReader(new FileReader(matchesFile))){
            String line = br.readLine();
            while ((line = br.readLine())!=null){
                String[] valuesOfMatches = line.split(",");
                String year = valuesOfMatches[1];
                if(Objects.equals(year, "2016")) {
                    String matchId = valuesOfMatches[0];
                    try (BufferedReader br1 = new BufferedReader(new FileReader(deliveriesFile))) {
                        String row = br1.readLine();
                        while ((row = br1.readLine()) != null) {
                            String[] valuesOfDelivery = row.split(",");
                            if (Objects.equals(valuesOfDelivery[0], matchId)){
                                String teamName = valuesOfDelivery[2];
                                int runs = Integer.parseInt(valuesOfDelivery[16]);
                                extraRuns.put(teamName,extraRuns.getOrDefault(teamName,0)+runs);
                            }
                        }
                    } catch (IOException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        for (Map.Entry<String, Integer> entry : extraRuns.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }
}
