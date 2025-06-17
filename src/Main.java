import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    private static final int MATCH_ID = 0;
    private static final int MATCH_SEASON = 1;
    private static final int MATCH_TEAM1 = 2;
    private static final int MATCH_TEAM2 = 3;
    private static final int MATCH_TOSS_WINNER = 4;
    private static final int MATCH_TOSS_DECISION = 5;
    private static final int MATCH_RESULT = 6;
    private static final int MATCH_WINNER = 7;
    private static final int MATCH_WIN_BY_RUNS = 8;
    private static final int MATCH_WIN_BY_WICKETS = 9;
    private static final int MATCH_PLAYER_OF_MATCH = 10;
    private static final int MATCH_VENUE = 11;

    private static final int DELIVERY_MATCH_ID = 0;
    private static final int DELIVERY_INNING = 1;
    private static final int DELIVERY_BATTING_TEAM = 2;
    private static final int DELIVERY_BOWLING_TEAM = 3;
    private static final int DELIVERY_OVER = 4;
    private static final int DELIVERY_BALL = 5;
    private static final int DELIVERY_BATSMAN = 6;
    private static final int DELIVERY_NON_STRIKER = 7;
    private static final int DELIVERY_BOWLER = 8;
    private static final int DELIVERY_IS_SUPER_OVER = 9;
    private static final int DELIVERY_WIDE_RUNS = 10;
    private static final int DELIVERY_BYE_RUNS = 11;
    private static final int DELIVERY_LEG_BYE_RUNS = 12;
    private static final int DELIVERY_NO_BALL_RUNS = 13;
    private static final int DELIVERY_PENALTY_RUNS = 14;
    private static final int DELIVERY_BATSMAN_RUNS = 15;
    private static final int DELIVERY_EXTRA_RUNS = 16;
    private static final int DELIVERY_TOTAL_RUNS = 17;

    public static class DeliveryData {
        int totalRunsScored;
        int totalLegalDeliveries;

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
        LOGGER.info("Starting AdditionalScenarios in IPL Application...");

        List<Match> matches = getMatchesDataFromDatabase();
        List<Delivery> deliveries = getDeliveriesDataFromDatabase();
        LOGGER.info("CSV data read successfully.");

        LOGGER.info("Executing Scenario 1: Matches played per year");
        findAllMatchesPlayedPerYear(matches);

        LOGGER.info("Executing Scenario 2: Matches won by each team");
        findAllTimeMatchWinsByTeam(matches);

        LOGGER.info("Executing Scenario 3: Extra runs conceded in 2016");
        findAllExtraRunsConcededIn2016(matches, deliveries);

        LOGGER.info("Executing Scenario 4: Top economical bowlers in 2015");
        findTopEconomicalBowlersIn2015(matches, deliveries);

        LOGGER.info("Executing Scenario 5: Teams wins both Toss and Match");
        findTeamsWinsBothTossAndMatch(matches);

        LOGGER.info("Executing Scenario 6: Player having more sixes in match with venue");
        findAllPlayersHavingMoreSixesWithVenue(matches, deliveries);

        LOGGER.info("Executing Scenario 7: Highest run chase in IPL");
        findHighestRunChase(matches, deliveries);

        LOGGER.info("Executing Scenario 8: Top five partnerships in IPL");
        findTopFivePartnerships(deliveries);

        LOGGER.info("Executing Scenario 9: Bowlers against Virat Kohli");
        findBowlersAgainstVirat(deliveries);

        LOGGER.info("Executing Scenario 7: Top Bowlers against Virat Kohli");
        findTopEconomicalBowlersAgainstVirat(deliveries);

        LOGGER.info("All scenarios processed successfully.");
        LOGGER.info(() -> "Is 20 a happy number? " + happyNumber(20));
    }

    private static List<Delivery> getDeliveriesData() {
        List<Delivery> deliveries = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/data/deliveries.csv"))) {
            LOGGER.info("Reading delivery data from CSV...");

            String line = br.readLine();

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                Delivery delivery = new Delivery();

                delivery.setMatchId(values[DELIVERY_MATCH_ID]);
                delivery.setInning(Integer.parseInt(values[DELIVERY_INNING]));
                delivery.setBattingTeam(values[DELIVERY_BATTING_TEAM]);
                delivery.setBowlingTeam(values[DELIVERY_BOWLING_TEAM]);
                delivery.setOver(Integer.parseInt(values[DELIVERY_OVER]));
                delivery.setBall(Integer.parseInt(values[DELIVERY_BALL]));
                delivery.setBatsman(values[DELIVERY_BATSMAN]);
                delivery.setNonStriker(values[DELIVERY_NON_STRIKER]);
                delivery.setBowler(values[DELIVERY_BOWLER]);
                delivery.setIsSuperOver(Integer.parseInt(values[DELIVERY_IS_SUPER_OVER]));
                delivery.setWideRuns(Integer.parseInt(values[DELIVERY_WIDE_RUNS]));
                delivery.setByeRuns(Integer.parseInt(values[DELIVERY_BYE_RUNS]));
                delivery.setLegbyeRuns(Integer.parseInt(values[DELIVERY_LEG_BYE_RUNS]));
                delivery.setNoBallRuns(Integer.parseInt(values[DELIVERY_NO_BALL_RUNS]));
                delivery.setPenaltyRuns(Integer.parseInt(values[DELIVERY_PENALTY_RUNS]));
                delivery.setBatsmanRuns(Integer.parseInt(values[DELIVERY_BATSMAN_RUNS]));
                delivery.setExtraRuns(Integer.parseInt(values[DELIVERY_EXTRA_RUNS]));
                delivery.setTotalRuns(Integer.parseInt(values[DELIVERY_TOTAL_RUNS]));

                deliveries.add(delivery);
            }
        } catch (IOException e) {
            LOGGER.severe(() -> "Error reading deliveries.csv: " + e.getMessage());
        }
        LOGGER.info("Delivery data loaded successfully");
        return deliveries;
    }

    private static List<Match> getMatchesDataFromDatabase() {
        List<Match> matches = new ArrayList<>();

        String url = "jdbc:postgresql://localhost:5432/ipl";
        String user = "postgres";
        String password = "Sasikala@2361";

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM matches");

            while (resultSet.next()) {
                Match match = new Match();
                match.setId(resultSet.getString("id"));
                match.setSeason(resultSet.getString("season"));
                match.setTeam1(resultSet.getString("team1"));
                match.setTeam2(resultSet.getString("team2"));
                match.setTossWinner(resultSet.getString("toss_winner"));
                match.setTossDecision(resultSet.getString("toss_decision"));
                match.setResult(resultSet.getString("result"));
                match.setWinner(resultSet.getString("winner"));
                match.setWinByRuns(resultSet.getString("win_by_runs"));
                match.setWinByWickets(resultSet.getString("win_by_wickets"));
                match.setPlayerOfMatch(resultSet.getString("player_of_match"));
                match.setVenue(resultSet.getString("venue"));

                matches.add(match);
            }
        } catch (Exception e) {
            LOGGER.severe(() -> "Error reading matches.csv: " + e.getMessage());
        }
        LOGGER.info("Match data loaded successfully");
        return matches;
    }

    private static List<Delivery> getDeliveriesDataFromDatabase() {
        List<Delivery> deliveries = new ArrayList<>();

        String url = "jdbc:postgresql://localhost:5432/ipl";
        String user = "postgres";
        String password = "Sasikala@2361";

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM deliveries");

            while (resultSet.next()) {
                Delivery delivery = new Delivery();
                delivery.setMatchId(resultSet.getString("match_id"));
                delivery.setInning(resultSet.getInt("inning"));
                delivery.setBattingTeam(resultSet.getString("batting_team"));
                delivery.setBowlingTeam(resultSet.getString("bowling_team"));
                delivery.setOver(resultSet.getInt("over"));
                delivery.setBall(resultSet.getInt("ball"));
                delivery.setBatsman(resultSet.getString("batsman"));
                delivery.setNonStriker(resultSet.getString("non_striker"));
                delivery.setBowler(resultSet.getString("bowler"));
                delivery.setIsSuperOver(resultSet.getInt("is_super_over"));
                delivery.setWideRuns(resultSet.getInt("wide_runs"));
                delivery.setByeRuns(resultSet.getInt("bye_runs"));
                delivery.setLegbyeRuns(resultSet.getInt("legbye_runs"));
                delivery.setNoBallRuns(resultSet.getInt("noball_runs"));
                delivery.setPenaltyRuns(resultSet.getInt("penalty_runs"));
                delivery.setBatsmanRuns(resultSet.getInt("batsman_runs"));
                delivery.setExtraRuns(resultSet.getInt("extra_runs"));
                delivery.setTotalRuns(resultSet.getInt("total_runs"));
                delivery.setPlayerDismissed(resultSet.getString("player_dismissed"));

                deliveries.add(delivery);
            }

            connection.close();
        } catch (Exception e) {
            LOGGER.severe(() -> "Error reading deliveries from database: " + e.getMessage());
        }
        LOGGER.info("Deliveries data loaded successfully");
        return deliveries;
    }
    private static List<Match> getMatchesData() {
        List<Match> matches = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("src/data/matches.csv"))) {
            LOGGER.info("Reading match data from CSV...");

            String line = br.readLine();

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                Match match = new Match();
                match.setId(values[MATCH_ID]);
                match.setSeason(values[MATCH_SEASON]);
                match.setTeam1(values[MATCH_TEAM1]);
                match.setTeam2(values[MATCH_TEAM2]);
                match.setTossWinner(values[MATCH_TOSS_WINNER]);
                match.setTossDecision(values[MATCH_TOSS_DECISION]);
                match.setResult(values[MATCH_RESULT]);
                match.setWinner(values[MATCH_WINNER]);
                match.setWinByRuns(values[MATCH_WIN_BY_RUNS]);
                match.setWinByWickets(values[MATCH_WIN_BY_WICKETS]);
                match.setPlayerOfMatch(values[MATCH_PLAYER_OF_MATCH]);
                match.setVenue(values[MATCH_VENUE]);

                matches.add(match);
            }
        } catch (IOException e) {
            LOGGER.severe(() -> "Error reading matches.csv: " + e.getMessage());
        }
        LOGGER.info("Match data loaded successfully");
        return matches;
    }

    private static void findAllMatchesPlayedPerYear(List<Match> matches) {
        Map<String, Integer> seasonAndMatchesPlayedPerYear = new HashMap<>();

        for (Match match : matches) {
            String season = match.getSeason();
            seasonAndMatchesPlayedPerYear.put(season, seasonAndMatchesPlayedPerYear.getOrDefault(season, 0) + 1);
        }

        LOGGER.info("Number of matches played per year of all the years in IPL.");

        for (Map.Entry<String, Integer> entry : seasonAndMatchesPlayedPerYear.entrySet()) {
            LOGGER.info(entry.getKey() + ": " + entry.getValue() + " matches");
        }
    }

    private static void findAllTimeMatchWinsByTeam(List<Match> matches) {
        Map<String, Integer> winningMatchesAndCount = new HashMap<>();

        for (Match match : matches) {
            String winner = match.getWinner();
            String result = match.getResult();

            if (winner != null && !winner.isEmpty() && Objects.equals(result, "NO_RESULT")) {
                winner = "NO_RESULT";
            }

            winningMatchesAndCount.put(winner, winningMatchesAndCount.getOrDefault(winner, 0) + 1);
        }

        LOGGER.info("Number of matches won of all teams over all the years of IPL.");

        for (Map.Entry<String, Integer> entry : winningMatchesAndCount.entrySet()) {
            LOGGER.info(entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void findAllExtraRunsConcededIn2016(List<Match> matches, List<Delivery> deliveries) {
        Map<String, Integer> bowlingTeamWithExtraRuns = new HashMap<>();
        Set<String> matchIds = new HashSet<>();

        for (Match match : matches) {
            String season = match.getSeason();

            if (Objects.equals(season, "2016")) {
                matchIds.add(match.getId());
            }
        }

        for (Delivery delivery : deliveries) {
            if (matchIds.contains(delivery.getMatchId())) {
                String bowlingTeam = delivery.getBowlingTeam();
                int runs = delivery.getExtraRuns();

                bowlingTeamWithExtraRuns.put(bowlingTeam, bowlingTeamWithExtraRuns.getOrDefault(bowlingTeam, 0) + runs);
            }
        }

        LOGGER.info("For the year 2016 get the extra runs conceded per team.");

        for (Map.Entry<String, Integer> entry : bowlingTeamWithExtraRuns.entrySet()) {
            LOGGER.info(entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void findTopEconomicalBowlersIn2015(List<Match> matches, List<Delivery> deliveries) {
        Set<String> matchIds = new HashSet<>();
        Map<String, DeliveryData> bowlerAndDeliveryData = new HashMap<>();
        Map<String, Float> bowlerEconomy = new HashMap<>();
        int count = 0;

        for (Match match : matches) {
            if (Objects.equals(match.getSeason(), "2015")) {
                matchIds.add(match.getId());
            }
        }

        for (Delivery delivery : deliveries) {
            if (matchIds.contains(delivery.getMatchId())) {
                String bowler = delivery.getBowler();
                int totalRuns = delivery.getWideRuns() + delivery.getNoBallRuns() +
                        delivery.getPenaltyRuns() + delivery.getBatsmanRuns();
                int legalDeliveries = (delivery.getWideRuns() == 0 && delivery.getNoBallRuns() == 0) ? 1 : 0;

                bowlerAndDeliveryData.putIfAbsent(bowler, new DeliveryData());
                DeliveryData details = bowlerAndDeliveryData.get(bowler);
                details.setTotalRunsScored(details.getTotalRunsScored() + totalRuns);
                details.setTotalLegalDeliveries(details.getTotalLegalDeliveries() + legalDeliveries);
            }
        }

        for (Map.Entry<String, DeliveryData> entry : bowlerAndDeliveryData.entrySet()) {
            DeliveryData deliveryData = entry.getValue();

            if (deliveryData.getTotalLegalDeliveries() == 0) continue;

            float economy = (float) (deliveryData.getTotalRunsScored() * 6) / deliveryData.getTotalLegalDeliveries();
            bowlerEconomy.put(entry.getKey(), economy);
        }

        List<Map.Entry<String, Float>> bowlerWithEconomy = new ArrayList<>(bowlerEconomy.entrySet());
        bowlerWithEconomy.sort(Map.Entry.comparingByValue());

        LOGGER.info("Top 5 Economical Bowlers (2015):");

        for (Map.Entry<String, Float> entry : bowlerWithEconomy) {
            LOGGER.info(entry.getKey() + ": " + entry.getValue());

            count = count + 1;
            if (count == 5) break;
        }
    }

    private static void findTeamsWinsBothTossAndMatch(List<Match> matches) {
        Map<String, Integer> teamWinsBothTossAndMatch = new HashMap<>();

        for (Match match : matches) {
            if (Objects.equals(match.getTossWinner(), match.getWinner())) {
                teamWinsBothTossAndMatch.put(match.getTossWinner(),
                        teamWinsBothTossAndMatch.getOrDefault(match.getTossWinner(), 0) + 1);
            }
        }

        LOGGER.info("Teams which wins both toss and game");

        for (Map.Entry<String, Integer> entry : teamWinsBothTossAndMatch.entrySet()) {
            LOGGER.info(entry.getKey() + ": " + entry.getValue());
        }
    }

    private static boolean happyNumber(int num) {
        Set<Integer> uniqueNumbers = new HashSet<>();

        while (!uniqueNumbers.contains(num)) {
            uniqueNumbers.add(num);
            num = squareOf(num);
        }

        return num == 1;
    }

    private static int squareOf(int n) {
        int result = 0;

        while (n > 0) {
            int digit = n % 10;
            result += (digit * digit);
            n = n / 10;
        }

        return result;
    }

    public static void findTopFivePartnerships(List<Delivery> deliveries) {
        Map<String, Integer> batterNonStrickerAndPartnershipRuns = new HashMap<>();
        Map<String, Integer> activePartnershipToCurrentRuns = new HashMap<>();

        for (Delivery delivery : deliveries) {
            int innings = delivery.getInning();
            String batsman = delivery.getBatsman();
            String nonStriker = delivery.getNonStriker();
            List<String> battingPair = Arrays.asList(batsman, nonStriker);
            Collections.sort(battingPair);

            String partnershipKey = "MatchID: " + delivery.getMatchId() + " Innings: " + innings + " " +
                    battingPair.get(0) + " & " + battingPair.get(1);
            activePartnershipToCurrentRuns.put(partnershipKey,
                    activePartnershipToCurrentRuns.getOrDefault(partnershipKey, 0) +
                            delivery.getTotalRuns());

            String playerDismissed = delivery.getPlayerDismissed() == null ? " " : delivery.getPlayerDismissed();

            if (playerDismissed.equals(batsman) || playerDismissed.equals(nonStriker)) {
                batterNonStrickerAndPartnershipRuns.put(partnershipKey,
                        activePartnershipToCurrentRuns.get(partnershipKey));
            } else {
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
                    batterNonStrickerAndPartnershipRuns.put(partnershipKey,
                            activePartnershipToCurrentRuns.get(partnershipKey));
                    activePartnershipToCurrentRuns.remove(partnershipKey);
                }
            }
        }

        List<Map.Entry<String, Integer>> sortedPartnerships = new
                ArrayList<>(batterNonStrickerAndPartnershipRuns.entrySet());
        sortedPartnerships.sort((a, b) -> b.getValue() - a.getValue());

        LOGGER.info("Top 5 Partnerships:");

        for (int i = 0; i < Math.min(5, sortedPartnerships.size()); i++) {
            Map.Entry<String, Integer> entry = sortedPartnerships.get(i);
            LOGGER.info(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void findHighestRunChase(List<Match> matches, List<Delivery> deliveries) {
        Set<String> matchIds = new HashSet<>();
        Map<String, Integer> teamAndSecondInningsScore = new HashMap<>();
        Map<String, Integer> matchIdTeamAndCurrentMatchScore = new HashMap<>();
        String teamWithHighestChase = null;
        int highestChaseScore = 0;

        for (Match match : matches) {
            String bowlingTeamFirstInnings;

            if ("bat".equalsIgnoreCase(match.getTossDecision())) {
                bowlingTeamFirstInnings = match.getTossWinner().equals(match.getTeam1()) ?
                        match.getTeam2() : match.getTeam1();
            } else {
                bowlingTeamFirstInnings = match.getTossWinner();
            }

            if (bowlingTeamFirstInnings.equals(match.getWinner())) {
                matchIds.add(match.getId());
            }
        }

        for (Delivery delivery : deliveries) {
            if (delivery.getInning() == 2 && matchIds.contains(delivery.getMatchId())) {
                String team = delivery.getBattingTeam();
                String matchKey = delivery.getMatchId() + "_" + team;

                int newTotal = matchIdTeamAndCurrentMatchScore.getOrDefault(matchKey, 0) +
                        delivery.getTotalRuns();
                matchIdTeamAndCurrentMatchScore.put(matchKey, newTotal);
                int currentHighest = teamAndSecondInningsScore.getOrDefault(team, 0);

                if (newTotal > currentHighest) {
                    teamAndSecondInningsScore.put(team, newTotal);
                }
            }
        }

        for (Map.Entry<String, Integer> entry : teamAndSecondInningsScore.entrySet()) {
            if (entry.getValue() > highestChaseScore) {
                highestChaseScore = entry.getValue();
                teamWithHighestChase = entry.getKey();
            }
        }

        if (teamWithHighestChase != null) {
            LOGGER.info("Highest run chase in entire IPL");
            LOGGER.info(teamWithHighestChase + ": " + highestChaseScore);
        } else {
            LOGGER.info("No successful run chases found in the data");
        }
    }

    public static void findBowlersAgainstVirat(List<Delivery> deliveries) {
        Set<String> bowlersAgainstVirat = new HashSet<>();

        for (Delivery delivery : deliveries) {
            if (Objects.equals(delivery.getBatsman(), "V Kohli")) {
                bowlersAgainstVirat.add(delivery.getBowler());
            }
        }

        LOGGER.info("Bowlers against V Kohli");

        for (String s : bowlersAgainstVirat) {
            LOGGER.info(s);
        }
    }

    public static void findTopEconomicalBowlersAgainstVirat(List<Delivery> deliveries) {
        Map<String, DeliveryData> totalRunsAndLegalBalls = new HashMap<>();
        Map<String, Float> bowlerEconomyMap = new HashMap<>();

        for (Delivery delivery : deliveries) {
            if (delivery.getBatsman().equals("V Kohli")) {
                String bowler = delivery.getBowler();
                int totalRuns = delivery.getWideRuns() + delivery.getNoBallRuns() +
                        delivery.getPenaltyRuns() + delivery.getBatsmanRuns();
                int legalDeliveries = (delivery.getWideRuns() == 0 && delivery.getNoBallRuns() == 0) ? 1 : 0;

                totalRunsAndLegalBalls.putIfAbsent(bowler, new DeliveryData());
                DeliveryData deliveryDetails = totalRunsAndLegalBalls.get(bowler);
                deliveryDetails.setTotalRunsScored(deliveryDetails.getTotalRunsScored() + totalRuns);
                deliveryDetails.setTotalLegalDeliveries(deliveryDetails.getTotalLegalDeliveries() + legalDeliveries);
            }
        }

        for (Map.Entry<String, DeliveryData> entry : totalRunsAndLegalBalls.entrySet()) {
            String bowler = entry.getKey();
            DeliveryData details = entry.getValue();

            if (details.getTotalLegalDeliveries() == 0) continue;

            if (details.getTotalLegalDeliveries() > 0) {
                float economy = (float) details.getTotalRunsScored() * 6 / details.getTotalLegalDeliveries();

                if (economy > 0) {
                    bowlerEconomyMap.put(bowler, economy);
                }
            }
        }
        List<Map.Entry<String, Float>> economyList = new ArrayList<>(bowlerEconomyMap.entrySet());
        economyList.sort(Map.Entry.comparingByValue());

        LOGGER.info("Top 5 Economical Bowlers against Kohli:");

        int count = 0;

        for (Map.Entry<String, Float> entry : economyList) {
            LOGGER.info(entry.getKey() + ": " + entry.getValue());

            count = count + 1;
            if (count == 5) break;
        }
    }

    private static void findAllPlayersHavingMoreSixesWithVenue(List<Match> matches, List<Delivery> deliveries) {
        Map<String, Map<String, String>> matchIdWithSeasonAndVenue = new HashMap<>();
        Map<String, Map<String, Integer>> playerHavingMoreSixes = new HashMap<>();

        for (Match match : matches) {
            matchIdWithSeasonAndVenue.putIfAbsent(match.getId(), new HashMap<>());
            Map<String, String> matchIdWithSeason = matchIdWithSeasonAndVenue.get(match.getId());
            matchIdWithSeason.put(match.getSeason(), match.getVenue());
        }

        for (Delivery delivery : deliveries) {
            if (!matchIdWithSeasonAndVenue.containsKey(delivery.getMatchId())) continue;
            Map<String, String> seasonWithVenue = matchIdWithSeasonAndVenue.get(delivery.getMatchId());
            String season = "";
            String venue = "";

            for (Map.Entry<String, String> entry : seasonWithVenue.entrySet()) {
                season = entry.getKey();
                venue = entry.getValue();
            }

            String team = delivery.getBattingTeam();
            String batsman = delivery.getBatsman();

            if (delivery.getBatsmanRuns() == 6) {
                String groupKey = season + ": Stadium : " + venue + " | Team: " + team;

                playerHavingMoreSixes.putIfAbsent(groupKey, new HashMap<>());
                Map<String, Integer> playerSixesMap = playerHavingMoreSixes.get(groupKey);
                playerSixesMap.put(batsman, playerSixesMap.getOrDefault(batsman, 0) + 1);
            }
        }

        LOGGER.info("Players with most sixes per team per season:");

        for (Map.Entry<String, Map<String, String>> entry : matchIdWithSeasonAndVenue.entrySet()) {
            Map<String, String> matchVenueWithSeason = entry.getValue();

            for (Map.Entry<String, String> idWithSeason : matchVenueWithSeason.entrySet()) {
                LOGGER.info(idWithSeason.getKey() + " - " + idWithSeason.getValue());
            }

            for (Map.Entry<String, Map<String, Integer>> playerWithSixes : playerHavingMoreSixes.entrySet()) {
                String groupKey = playerWithSixes.getKey();

                Map<String, Integer> playerSixesMap = playerWithSixes.getValue();
                int maxSixes = Collections.max(playerSixesMap.values());

                StringBuilder logBuilder = new StringBuilder();
                logBuilder.append(groupKey).append("\n");

                for (Map.Entry<String, Integer> playerEntry : playerSixesMap.entrySet()) {
                    if (playerEntry.getValue() == maxSixes) {
                        logBuilder.append("  ")
                                .append(playerEntry.getKey())
                                .append(" - ")
                                .append(playerEntry.getValue())
                                .append(" sixes\n");
                    }
                }

                LOGGER.info(() -> logBuilder.toString().trim());
            }
        }
    }
}
