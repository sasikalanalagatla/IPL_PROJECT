import java.util.Scanner;

import scenarios.MatchesPerYearCounter;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String file = sc.next();
        System.out.println("file found");
        MatchesPerYearCounter.matchesPerYearCount(file);
        sc.close();
    }
}