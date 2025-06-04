import java.util.Scanner;

import scenarios.MatchesPerYearCounter;
import scenarios.NoOfMatchesWon;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String file = sc.next();
        //MatchesPerYearCounter.matchesPerYearCount(file);
        NoOfMatchesWon.matchesWon(file);
        sc.close();
    }
}