package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Comparator;

public class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Player> players = new ArrayList<>();


        System.out.println("Provide the number of players: ");
        int numPlayers = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numPlayers; i++) {
            System.out.println("Please provide the name and score of the player "+(i+1)+" separating name and score with an space: ");
            String readingLine = scanner.nextLine();
            players.add(new Player(readingLine.split("\\s+")[0],  Integer.parseInt(readingLine.split("\\s+")[1])));
        }

        List<Player> sortedPlayers = players.stream()
                .sorted(new Checker())
                .toList();

        for (Player p : sortedPlayers)
            System.out.println(p.name +" "+ p.score);

    }
}
