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
    private static final int SIX = 6;
    public static final String VIRAT_KOHLI="V Kohli";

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

        getAllMatchesPlayedPerYear(matches);
        getAllTimeMatchWinsByTeam(matches);
        getAllExtraRunsConcededIn2016(matches,deliveries);
        getTopEconomicalBowlersIn2015(matches,deliveries);
        getTeamsWinsBothTossAndMatch(matches);
        System.out.println(happyNumber(20));
        getAllPlayersHavingMoreSixes(matches,deliveries);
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
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void getTopEconomicalBowlersIn2015(List<Match> matches, List<Delivery> deliveries) {
        System.out.println("Top 5 Economical Bowlers (2015):");

        Set<String> matchIds2015 = new HashSet<>();
        Map<String, DeliveryDetails> totalRunsAndLegalBalls = new HashMap<>();

        for (Match match : matches) {
            if (Objects.equals(match.getSeason(), SEASON_SPECIFIED_FOR_ECONOMICAL_BOWLER)) {
                matchIds2015.add(match.getId());
            }
        }

        for (Delivery delivery : deliveries) {
            if (matchIds2015.contains(delivery.getMatchId())) {
                String bowler = delivery.getBowler();
                int totalRuns = delivery.getWideRuns() + delivery.getNoBallRuns() +
                        delivery.getPenaltyRuns() + delivery.getBatsmanRuns();
                int legalDeliveries = (delivery.getWideRuns() == 0 && delivery.getNoBallRuns() == 0) ? 1 : 0;

                totalRunsAndLegalBalls.putIfAbsent(bowler, new DeliveryDetails());
                DeliveryDetails details = totalRunsAndLegalBalls.get(bowler);
                details.setTotalRunsScored(details.getTotalRunsScored() + totalRuns);
                details.setTotalLegalDeliveries(details.getTotalLegalDeliveries() + legalDeliveries);
            }
        }

        Map<String, Float> bowlerEconomyMap = new HashMap<>();
        for (Map.Entry<String, DeliveryDetails> entry : totalRunsAndLegalBalls.entrySet()) {
            DeliveryDetails details = entry.getValue();
            if (details.getTotalLegalDeliveries() == 0) continue;
            float economy = (float) details.getTotalRunsScored() * 6 / details.getTotalLegalDeliveries();
            bowlerEconomyMap.put(entry.getKey(), economy);
        }

        List<Map.Entry<String, Float>> economyList = new ArrayList<>(bowlerEconomyMap.entrySet());
        economyList.sort(Map.Entry.comparingByValue());

        int count = 0;
        for (Map.Entry<String, Float> entry : economyList) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
            count++;
            if (count == 5) break;
        }
    }

    private static void getTeamsWinsBothTossAndMatch(List<Match> matches){
        System.out.println("Teams which wins both toss and game");

        Map<String,Integer> teamWinsBothTossAndMatch = new HashMap<>();

        for (Match match : matches){
            if (Objects.equals(match.getTossWinner(),match.getWinner())){
                teamWinsBothTossAndMatch.put(match.getTossWinner(),
                        teamWinsBothTossAndMatch.getOrDefault(match.getTossWinner(),0)+1);
            }
        }
        for(Map.Entry<String,Integer> entry : teamWinsBothTossAndMatch.entrySet()){
            System.out.println(entry.getKey()+": "+entry.getValue());
        }
    }

    private static boolean happyNumber(int n){
        Set<Integer> num = new HashSet<>();
        while (!num.contains(n)){
            num.add(n);
            n = squareOf(n);
        }
        return n == 1;
    }
    private static int squareOf(int n){
        int res = 0;
        while (n > 0){
            int num = n % 10;
            res += (num * num);
            n = n / 10;
        }
        return res;
    }

    private static void getAllPlayersHavingMoreSixes(List<Match> matches, List<Delivery> deliveries){
        Map<String,String> matchIdWithSeason = new HashMap<>();
        Map<String, Map<String, Integer>> playerHavingMoreSixes = new HashMap<>();

        for (Match match : matches){
            matchIdWithSeason.put(match.getId(),match.getSeason());
        }

        for (Delivery delivery : deliveries) {
            if (!matchIdWithSeason.containsKey(delivery.getMatchId())) continue;
            String season = matchIdWithSeason.get(delivery.getMatchId());
            String team = delivery.getBattingTeam();
            String batsman = delivery.getBatsman();

            if (delivery.getBatsmanRuns() == SIX) {
                String groupKey = "Season: " + season + " | Team: " + team;

                playerHavingMoreSixes.putIfAbsent(groupKey, new HashMap<>());
                Map<String, Integer> playerSixesMap = playerHavingMoreSixes.get(groupKey);

                playerSixesMap.put(batsman, playerSixesMap.getOrDefault(batsman, 0) + 1);
            }
        }

        System.out.println("Players with most sixes per team per season:");
        for (Map.Entry<String, Map<String, Integer>> entry : playerHavingMoreSixes.entrySet()) {
            String groupKey = entry.getKey();
            Map<String, Integer> playerSixesMap = entry.getValue();
            int maxSixes = Collections.max(playerSixesMap.values());

            System.out.println(groupKey);
            for (Map.Entry<String, Integer> playerEntry : playerSixesMap.entrySet()) {
                if (playerEntry.getValue() == maxSixes) {
                    System.out.println("  " + playerEntry.getKey() + " - " + playerEntry.getValue() + " sixes");
                }
            }
        }
    }

    public static void  topPartnerships(List<Delivery> deliveries){
        Map<String,Integer> partnerShips = new HashMap<>();
        Map<String, Integer> ongoingPartnerships = new HashMap<>();

        for (Delivery delivery : deliveries) {
            int innings = delivery.getInning();
            String batsman = delivery.getBatsman();
            String non_striker = delivery.getNonStriker();
            List<String> battingPair = Arrays.asList(batsman, non_striker);
            Collections.sort(battingPair);

            String partnershipKey = "MatchID: " + delivery.getMatchId() + " Innings: " + innings + " " +
                    battingPair.get(0) + " & " + battingPair.get(1);
            ongoingPartnerships.put(partnershipKey,
                    ongoingPartnerships.getOrDefault(partnershipKey, 0) + delivery.getTotalRuns());

            String playerDismissed = delivery.getPlayerDismissed().equals(" ") ? " " : delivery.getPlayerDismissed();

            if (playerDismissed.equals(batsman) || playerDismissed.equals(non_striker)) {
                partnerShips.put(partnershipKey, ongoingPartnerships.get(partnershipKey));
            }else {
                int currentIndex = deliveries.indexOf(delivery);
                boolean isLastDelivery = currentIndex == deliveries.size() - 1;
                boolean inningsEnded = false;

                if (!isLastDelivery) {
                    Delivery nextDelivery = deliveries.get(currentIndex + 1);
                    if (!nextDelivery.getMatchId().equals(delivery.getMatchId()) ||
                            nextDelivery.getInning() != innings) {
                        inningsEnded = true;
                    }
                } else {
                    inningsEnded = true;
                }

                if (inningsEnded) {
                    partnerShips.put(partnershipKey, ongoingPartnerships.get(partnershipKey));
                    ongoingPartnerships.remove(partnershipKey);
                }
            }
        }
        List<Map.Entry<String, Integer>> sortedPartnerships = new ArrayList<>(partnerShips.entrySet());
        sortedPartnerships.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("Top 5 Partnerships:");
        for (int i = 0; i < Math.min(5, sortedPartnerships.size()); i++) {
            Map.Entry<String, Integer> entry = sortedPartnerships.get(i);
            System.out.println(entry.getKey() + " Runs: " + entry.getValue());
        }
    }

    public static void highestRunChase(List<Match> matches, List<Delivery> deliveries) {
        Set<String> matchIds = new HashSet<>();
        Map<String, Integer> secondInningsScore = new HashMap<>();

        for (Match match : matches){
            String bowlingTeamFirstInnings;
            if ("bat".equalsIgnoreCase(match.getTossDecision())) {
                bowlingTeamFirstInnings = match.getTossWinner().equals(match.getTeam1()) ?
                        match.getTeam2() : match.getTeam1();
            } else {
                bowlingTeamFirstInnings = match.getTossWinner();
            }
            if (bowlingTeamFirstInnings.equals(match.getWinner())){
                matchIds.add(match.getId());
            }
        }

        Map<String, Integer> currentMatchScore = new HashMap<>();

        for (Delivery delivery : deliveries) {
            if (delivery.getInning() == 2 && matchIds.contains(delivery.getMatchId())) {
                String team = delivery.getBattingTeam();
                String matchKey = delivery.getMatchId() + "_" + team;

                int newTotal = currentMatchScore.getOrDefault(matchKey, 0) + delivery.getTotalRuns();
                currentMatchScore.put(matchKey, newTotal);

                int currentHighest = secondInningsScore.getOrDefault(team, 0);
                if (newTotal > currentHighest) {
                    secondInningsScore.put(team, newTotal);
                }
            }
        }
        Map.Entry<String, Integer> maxEntry = null;

        for (Map.Entry<String, Integer> entry : secondInningsScore.entrySet()) {
            if (maxEntry == null || entry.getValue() > maxEntry.getValue()) {
                maxEntry = entry;
            }
        }
        assert maxEntry != null;
        System.out.println(maxEntry.getKey() + " " + maxEntry.getValue());
    }

    public static void bowlersAgainstVirat(List<Delivery> deliveries){
        Set<String> bowlersAgainstVirat = new HashSet<>();
        for (Delivery delivery : deliveries){
            if (Objects.equals(delivery.getBatsman(), VIRAT_KOHLI)){
                bowlersAgainstVirat.add(delivery.getBowler());
            }
        }
        for (String s : bowlersAgainstVirat){
            System.out.println(s);
        }
    }

    public static void getTopEconomicalBowlersAgainstVirat(List<Match> matches, List<Delivery> deliveries) {
        System.out.println("Top 5 Economical Bowlers against Virat Kohli:");

        Map<String, Main.DeliveryDetails> totalRunsAndLegalBalls = new HashMap<>();

        for (Delivery delivery : deliveries) {
            if (delivery.getBatsman().equals("V Kohli")) {
                String bowler = delivery.getBowler();
                int totalRuns = delivery.getWideRuns() + delivery.getNoBallRuns() +
                        delivery.getPenaltyRuns() + delivery.getBatsmanRuns();
                int legalDeliveries = (delivery.getWideRuns() == 0 && delivery.getNoBallRuns() == 0) ? 1 : 0;

                totalRunsAndLegalBalls.putIfAbsent(bowler, new Main.DeliveryDetails());
                Main.DeliveryDetails deliveryDetails = totalRunsAndLegalBalls.get(bowler);
                deliveryDetails.setTotalRunsScored(deliveryDetails.getTotalRunsScored() + totalRuns);
                deliveryDetails.setTotalLegalDeliveries(deliveryDetails.getTotalLegalDeliveries() + legalDeliveries);
            }
        }

        Map<String, Float> bowlerEconomyMap = new HashMap<>();
        for (Map.Entry<String, Main.DeliveryDetails> entry : totalRunsAndLegalBalls.entrySet()) {
            String bowler = entry.getKey();
            Main.DeliveryDetails details = entry.getValue();
            if (details.getTotalLegalDeliveries() == 0) continue;

            if (details.getTotalLegalDeliveries() > 0) {
                float economy = (float) details.getTotalRunsScored() * 6 / details.getTotalLegalDeliveries();
                if (economy > 0) {
                    bowlerEconomyMap.put(bowler,economy);
                }
            }
        }

        List<Map.Entry<String, Float>> economyList = new ArrayList<>(bowlerEconomyMap.entrySet());
        economyList.sort(Map.Entry.comparingByValue());

        int count = 0;
        for (Map.Entry<String, Float> entry : economyList) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
            count++;
            if (count == 5) break;
        }
    }
}
