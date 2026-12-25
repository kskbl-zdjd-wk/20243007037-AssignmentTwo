package com.example.whackamole;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;

/**
 * Unit tests for the in-memory Singleton leaderboard.
 */
public class LeaderboardTest {

    private Leaderboard leaderboard;

    @Before
    public void resetSingleton() throws Exception {
        Field instanceField = Leaderboard.class.getDeclaredField("leaderboardInstance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
        leaderboard = Leaderboard.getInstance();
    }

    @Test
    public void getInstanceAlwaysReturnsTheSameObject() {
        assertSame(leaderboard, Leaderboard.getInstance());
    }

    @Test
    public void updateLeaderboardSortsDescendingAndKeepsOnlyTopFive() {
        addScore("ten", 10);
        addScore("forty", 40);
        addScore("twenty", 20);
        addScore("thirty", 30);
        addScore("fifty", 50);
        addScore("twenty-five", 25);

        ArrayList<Player> results = leaderboard.getLeaderboard();

        assertEquals(5, results.size());
        assertEquals("fifty", results.get(0).getPlayerName());
        assertEquals("forty", results.get(1).getPlayerName());
        assertEquals("thirty", results.get(2).getPlayerName());
        assertEquals("twenty-five", results.get(3).getPlayerName());
        assertEquals("twenty", results.get(4).getPlayerName());
        assertEquals(50, results.get(0).getPlayerScore());
        assertEquals(20, results.get(4).getPlayerScore());
    }

    @Test
    public void laterHighScoreCanEnterAndRemoveLowestScore() {
        addScore("one", 1);
        addScore("two", 2);
        addScore("three", 3);
        addScore("four", 4);
        addScore("five", 5);
        addScore("winner", 99);

        ArrayList<Player> results = leaderboard.getLeaderboard();

        assertEquals(5, results.size());
        assertEquals("winner", results.get(0).getPlayerName());
        assertEquals(99, results.get(0).getPlayerScore());
        assertEquals("two", results.get(4).getPlayerName());
    }

    @Test
    public void duplicateNamesAndEqualScoresArePreservedInInsertionOrder() {
        addScore("Judy", 5);
        addScore("Mahnoor", 5);
        addScore("Judy", 7);

        ArrayList<Player> results = leaderboard.getLeaderboard();

        assertEquals(3, results.size());
        assertEquals("Judy", results.get(0).getPlayerName());
        assertEquals(7, results.get(0).getPlayerScore());
        assertEquals("Judy", results.get(1).getPlayerName());
        assertEquals(5, results.get(1).getPlayerScore());
        assertEquals("Mahnoor", results.get(2).getPlayerName());
        assertEquals(5, results.get(2).getPlayerScore());
    }

    private void addScore(String name, int score) {
        leaderboard.updateLeaderboard(new Player(name, null, score));
    }
}
