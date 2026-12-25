package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Entry screen containing the Play Game and Leaderboard buttons.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Called by the XML android:onClick attribute for the Play Game button.
     */
    public void onClickPlay(View view) {
        onClickPlay();
    }

    public void onClickPlay() {
        startActivity(new Intent(MainActivity.this, GameActivity.class));
    }

    /**
     * Called by the XML android:onClick attribute for the Leaderboard button.
     */
    public void onClickLeaderboard(View view) {
        onClickLeaderboard();
    }

    public void onClickLeaderboard() {
        startActivity(new Intent(MainActivity.this, LeaderboardActivity.class));
    }
}

