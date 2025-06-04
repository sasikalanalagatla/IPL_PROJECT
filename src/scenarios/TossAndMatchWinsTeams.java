package scenarios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class TossAndMatchWinsTeams {
    public static void tossAndMatchWins(String file){
        Map<String,Integer> wins = new HashMap<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))) {
            // toss - 6
            // winner - 10
            String line = br.readLine();
            while ((line = br.readLine())!=null){
                String[] values = line.split(",");
                if (Objects.equals(values[6], values[10])){
                    wins.put(values[6],wins.getOrDefault(values[6],0)+1);
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        for(Map.Entry<String,Integer> entry : wins.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }
}
