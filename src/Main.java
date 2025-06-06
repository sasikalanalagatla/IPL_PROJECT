import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    private static final int MATCH_ID = 0;
    private static final int SEASON = 1;
    private static final int CITY = 2;
    private static final int DATE = 3;
    private static final int TEAM1 = 4;
    private static final int TEAM2 = 5;
    private static final int TOSS_WINNER = 6;
    private static final int TOSS_DECISION = 7;
    private static final int RESULT = 8;
    private static final int DL_APPLIED = 9;
    private static final int WINNER = 10;
    private static final int WIN_BY_RUNS = 11;
    private static final int WIN_BY_WICKETS = 12;
    private static final int PLAYER_OF_MATCH = 13;
    private static final int VENUE = 14;
    private static final int UMPIRE1 = 15;
    private static final int UMPIRE2 = 16;
    private static final int UMPIRE3 = 17;

    private static final int DELIVERY_MATCH_ID = 0;
    private static final int INNING = 1;
    private static final int BATTING_TEAM = 2;
    private static final int BOWLING_TEAM = 3;
    private static final int OVER = 4;
    private static final int BALL = 5;
    private static final int BATSMAN = 6;
    private static final int NON_STRIKER = 7;
    private static final int BOWLER = 8;
    private static final int IS_SUPER_OVER = 9;
    private static final int WIDE_RUNS = 10;
    private static final int BYE_RUNS = 11;
    private static final int LEG_BYE_RUNS = 12;
    private static final int NO_BALL_RUNS = 13;
    private static final int PENALTY_RUNS = 14;
    private static final int BATSMAN_RUNS = 15;
    private static final int EXTRA_RUNS = 16;
    private static final int TOTAL_RUNS = 17;
    private static final int PLAYER_DISMISSED = 18;
    private static final int DISMISSAL_KIND = 19;
    private static final int FIELDER = 20;

    private static final String SEASON_SPECIFIED_FOR_EXTRA_RUNS = "2016";
    private static final String SEASON_SPECIFIED_FOR_ECONOMICAL_BOWLER = "2015";
    private static final String NO_RESULT = "no result";

    private static final String MATCHES_PATH = "src/data/matches.csv";
    private static final String DELIVERIES_PATH = "src/data/deliveries.csv";

    public static class DeliveryDetails {
        int totalRunsScored;
        int totalLegalDeliveries;

        public DeliveryDetails() {
        }

        public int getTotalRunsScored() {
            return totalRunsScored;
        }

        public void setTotalRunsScored(int totalRunsScored) {
            this.totalRunsScored = totalRunsScored;
        }

        public int getTotalLegalDeliveries() {
            return totalLegalDeliveries;
        }

        public void setTotalLegalDeliveries(int totalLegalDeliveries) {
            this.totalLegalDeliveries = totalLegalDeliveries;
        }
    }

    public static void main(String[] args) {
        List<Match> matches = getMatchesData();
        List<Delivery> deliveries = getDeliveriesData();

        /*getAllMatchesPlayedPerYear(matches);
        getAllTimeMatchWinsByTeam(matches);
        getAllExtraRunsConcededIn2016(matches,deliveries);
        getTopEconomicalBowlersIn2015(matches,deliveries);
        getTeamsWinsBothTossAndMatch(matches);*/
        getTopEconomicalBowlersIn2015(matches,deliveries);

        //AdditionalScenarios.topPartnerships(deliveries);
        //AdditionalScenarios.highestRunChase(matches,deliveries);
        //AdditionalScenarios.bowlersAgainstVirat(deliveries);
    }

    private static List<Delivery> getDeliveriesData() {
        List<Delivery> deliveries = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(DELIVERIES_PATH))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",",-1);
                Delivery delivery = new Delivery();
                delivery.setMatchId(values[DELIVERY_MATCH_ID]);
                delivery.setInning(Integer.parseInt(values[INNING]));
                delivery.setBattingTeam(values[BATTING_TEAM]);
                delivery.setBowlingTeam(values[BOWLING_TEAM]);
                delivery.setOver(Integer.parseInt(values[OVER]));
                delivery.setBall(Integer.parseInt(values[BALL]));
                delivery.setBatsman(values[BATSMAN]);
                delivery.setNonStriker(values[NON_STRIKER]);
                delivery.setBowler(values[BOWLER]);
                delivery.setIsSuperOver(Integer.parseInt(values[IS_SUPER_OVER]));
                delivery.setWideRuns(Integer.parseInt(values[WIDE_RUNS]));
                delivery.setByeRuns(Integer.parseInt(values[BYE_RUNS]));
                delivery.setLegbyeRuns(Integer.parseInt(values[LEG_BYE_RUNS]));
                delivery.setNoBallRuns(Integer.parseInt(values[NO_BALL_RUNS]));
                delivery.setPenaltyRuns(Integer.parseInt(values[PENALTY_RUNS]));
                delivery.setBatsmanRuns(Integer.parseInt(values[BATSMAN_RUNS]));
                delivery.setExtraRuns(Integer.parseInt(values[EXTRA_RUNS]));
                delivery.setTotalRuns(Integer.parseInt(values[TOTAL_RUNS]));
                delivery.setPlayerDismissed(values[PLAYER_DISMISSED]);
                delivery.setDismissalKind(values[DISMISSAL_KIND]);
                delivery.setFielder(values[FIELDER]);

                deliveries.add(delivery);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return deliveries;
    }

    private static List<Match> getMatchesData() {
        List<Match> matches = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(MATCHES_PATH))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",",-1);

                Match match = new Match();
                match.setId(values[MATCH_ID]);
                match.setSeason(values[SEASON]);
                match.setCity(values[CITY]);
                match.setDate(values[DATE]);
                match.setTeam1(values[TEAM1]);
                match.setTeam2(values[TEAM2]);
                match.setTossWinner(values[TOSS_WINNER]);
                match.setTossDecision(values[TOSS_DECISION]);
                match.setResult(values[RESULT]);
                match.setDl_applied(values[DL_APPLIED]);
                match.setWinner(values[WINNER]);
                match.setWinByRuns(values[WIN_BY_RUNS]);
                match.setWinByWickets(values[WIN_BY_WICKETS]);
                match.setPlayerOfMatch(values[PLAYER_OF_MATCH]);
                match.setVenue(values[VENUE]);
                match.setUmpire1(values[UMPIRE1]);
                match.setUmpire2(values[UMPIRE2]);
                match.setUmpire3(values[UMPIRE3]);

                matches.add(match);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return matches;
    }

    private static void getAllMatchesPlayedPerYear(List<Match> matches){
        System.out.println("Number of matches played per year of all the years in IPL.");

        Map<String, Integer> matchesPlayedPerYear = new HashMap<>();

        for (Match match : matches){
            String season = match.getSeason();
            matchesPlayedPerYear.put(season, matchesPlayedPerYear.getOrDefault(season, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : matchesPlayedPerYear.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " matches");
        }
    }

    private static void getAllTimeMatchWinsByTeam(List<Match> matches){
        System.out.println("Number of matches won of all teams over all the years of IPL.");

        Map<String,Integer> totalMatchesWon = new HashMap<>();

        for (Match match : matches){
            String winner = match.getWinner();
            String result = match.getResult();
            if(winner.isEmpty() && Objects.equals(result, NO_RESULT)) {
                winner = NO_RESULT;
            }
            totalMatchesWon.put(winner,totalMatchesWon.getOrDefault(winner,0)+1);
        }

        for(Map.Entry<String,Integer> entry : totalMatchesWon.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }

    private static void getAllExtraRunsConcededIn2016(List<Match> matches, List<Delivery> deliveries) {
        System.out.println("For the year 2016 get the extra runs conceded per team.");

        Map<String,Integer> extraRuns = new HashMap<>();
        Set<String> matchIds = new HashSet<>();

        for (Match match : matches){
            String season = match.getSeason();
            if(Objects.equals(season, SEASON_SPECIFIED_FOR_EXTRA_RUNS)) {
                matchIds.add(match.getId());
            }
        }
        for (Delivery delivery : deliveries){
            if (matchIds.contains(delivery.getMatchId())){
                String bowlingTeam = delivery.getBowlingTeam();
                int runs = delivery.getExtraRuns();
                extraRuns.put(bowlingTeam,extraRuns.getOrDefault(bowlingTeam,0)+runs);
            }
        }

        for (Map.Entry<String, Integer> entry : extraRuns.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }

    private static void getTopEconomicalBowlersIn2015(List<Match> matches, List<Delivery> deliveries) {
        System.out.println("Top 5 Economical Bowlers (2015):");

        Set<String> matchIds = new HashSet<>();
        Map<String, DeliveryDetails> totalRunsAndLegalBalls = new HashMap<>();

        for (Match match : matches) {
            if (Objects.equals(match.getSeason(), SEASON_SPECIFIED_FOR_ECONOMICAL_BOWLER)) {
                matchIds.add(match.getId());
            }
        }

        for (Delivery delivery : deliveries) {
            if (matchIds.contains(delivery.getMatchId())) {
                String bowler = delivery.getBowler();
                int totalRuns = delivery.getWideRuns() + delivery.getNoBallRuns() +
                        delivery.getPenaltyRuns() + delivery.getBatsmanRuns();
                int legalDeliveries = (delivery.getWideRuns() == 0 && delivery.getNoBallRuns() == 0) ? 1 : 0;

                totalRunsAndLegalBalls.putIfAbsent(bowler, new DeliveryDetails());
                DeliveryDetails deliveryDetails = totalRunsAndLegalBalls.get(bowler);
                deliveryDetails.setTotalRunsScored(deliveryDetails.getTotalRunsScored() + totalRuns);
                deliveryDetails.setTotalLegalDeliveries(deliveryDetails.getTotalLegalDeliveries() + legalDeliveries);
            }
        }

        PriorityQueue<Map.Entry<String, Float>> pq = new PriorityQueue<>(
                (a, b) -> Float.compare(b.getValue(), a.getValue())
        );

        for (Map.Entry<String, DeliveryDetails> entry : totalRunsAndLegalBalls.entrySet()) {
            String bowler = entry.getKey();
            DeliveryDetails details = entry.getValue();

            float economy = (float) details.getTotalRunsScored() * 6 / details.getTotalLegalDeliveries();
            pq.offer(new AbstractMap.SimpleEntry<>(bowler, economy));

            if (pq.size() > 5) {
                pq.poll();
            }
        }

        List<Map.Entry<String, Float>> topEconomical = new ArrayList<>();
        while (!pq.isEmpty()) {
            topEconomical.add(pq.poll());
        }
        topEconomical.sort(Map.Entry.comparingByValue());

        for (Map.Entry<String, Float> entry : topEconomical) {
            System.out.println(entry.getKey()+entry.getValue());
        }
    }

    private static void getTeamsWinsBothTossAndMatch(List<Match> matches){
        System.out.println("Teams which wins both toss and game");

        Map<String,Integer> teamWinsBothTossAndMatch = new HashMap<>();

        for (Match match : matches){
            if (Objects.equals(match.getTossWinner(),match.getWinner())){
                teamWinsBothTossAndMatch.put(match.getTossWinner(),teamWinsBothTossAndMatch.getOrDefault(match.getTossWinner(),0)+1);
            }
        }
        for(Map.Entry<String,Integer> entry : teamWinsBothTossAndMatch.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }
}
