package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * In-memory leaderboard implemented as a Singleton design pattern.
 *
 * <p>Only the best five results are retained. Results are sorted by score in
 * descending order, and equal scores keep the order in which they were added.</p>
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;

    private final ArrayList<Player> leaderboard;
    private final int MAX_LEADERBOARD_SIZE = 5;

    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        if (newPlayer == null) {
            return;
        }

        leaderboard.add(newPlayer);
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}

