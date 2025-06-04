package scenarios.economicalBowler;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class TopEconomicalBowler {
    public static void topEconomicalBowlers(String matchesFile, String deliveriesFile){
        TreeMap<Float,List<String>> bowlers = new TreeMap<>(); // store economy and list of bowlers
        Set<String> matchIds = new HashSet<>(); // store match ids
        Map<String, DeliveryDetails> deliveries = new HashMap<>();
        /* store total runs and legal balls
        * total runs = no balls + wide balls + batsman balls + penalty
        * legal balls = not include no balls and wide balls
        */
        try(BufferedReader br = new BufferedReader(new FileReader(matchesFile))) {
            String line = br.readLine();
            while ((line=br.readLine())!=null){
                String[] matchValues = line.split(",");
                if(Objects.equals(matchValues[1], "2015")){
                    matchIds.add(matchValues[0]);
                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        try(BufferedReader br1 = new BufferedReader(new FileReader(deliveriesFile))) {
            String row = br1.readLine();
            while((row=br1.readLine())!=null){
                String[] deliveryValues = row.split(",");
                if (matchIds.contains(deliveryValues[0])){
                    int totalRuns = calculateTotalRuns(deliveryValues);
                    int legalDeliveries = calculateLegalDeliveries(deliveryValues);
                    String bowler = deliveryValues[8];
                    deliveries.putIfAbsent(bowler,new DeliveryDetails());
                    DeliveryDetails deliveryDetails = deliveries.get(bowler);
                    deliveryDetails.setTotalRunsScored(deliveryDetails.getTotalRunsScored()+totalRuns);
                    deliveryDetails.setTotalLegalDeliveries(deliveryDetails.getTotalLegalDeliveries()+legalDeliveries);
                    deliveries.put(bowler,deliveryDetails);

                }
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        for (Map.Entry<String,DeliveryDetails> entry : deliveries.entrySet()){
            String bowler = entry.getKey();
            float economy = calculateEconomy(deliveries,bowler);
            List<String> listOfBowlers = bowlers.computeIfAbsent(economy, k -> new ArrayList<>());
            listOfBowlers.add(bowler);
        }
        for (Map.Entry<Float,List<String>> entry : bowlers.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }
    private static int calculateTotalRuns(String[] deliveryValues){
        return Integer.parseInt(deliveryValues[10])+Integer.parseInt(deliveryValues[13])+
                Integer.parseInt(deliveryValues[14])+Integer.parseInt(deliveryValues[15]);
    }
    private static int calculateLegalDeliveries(String[] deliveryValues){
        int legalDeliveries = 0;
        if(Integer.parseInt(deliveryValues[10])==0 && Integer.parseInt(deliveryValues[13])==0){
            legalDeliveries++;
        }
        return legalDeliveries;
    }
    private static float calculateEconomy(Map<String, DeliveryDetails> deliveries, String bowler){
        DeliveryDetails deliveryDetails = deliveries.get(bowler);
        return ((float) (deliveryDetails.getTotalRunsScored() * 6) /deliveryDetails.getTotalLegalDeliveries());
    }
}
