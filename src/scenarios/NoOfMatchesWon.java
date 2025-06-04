package scenarios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class NoOfMatchesWon {
    public static void matchesWon(String file){
        Map<String,Integer> totalMatchesWon = new HashMap<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine();
            while ((line=br.readLine())!=null){
                String[] values = line.split(",");
                if(values.length>1){
                    String teamName = values[10];
                    String result = values[8];
                    if(teamName.isEmpty() ){
                        if(Objects.equals(result, "no result")) {
                            teamName = "No Result";
                        } else if (Objects.equals(result,"tie")) {
                            teamName = "Tie Matches";
                        }
                    }
                    totalMatchesWon.put(teamName,totalMatchesWon.getOrDefault(teamName,0)+1);
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        for(Map.Entry<String,Integer> entry : totalMatchesWon.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }
}
