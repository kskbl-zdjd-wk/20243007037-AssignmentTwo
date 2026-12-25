package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the top five players held by the Leaderboard singleton.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        int[] rowIds = {
                R.id.row_leaderboard_1,
                R.id.row_leaderboard_2,
                R.id.row_leaderboard_3,
                R.id.row_leaderboard_4,
                R.id.row_leaderboard_5
        };
        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1,
                R.id.iv_leaderboard_avatar2,
                R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4,
                R.id.iv_leaderboard_avatar5
        };
        int[] nameIds = {
                R.id.tv_leaderboard_name1,
                R.id.tv_leaderboard_name2,
                R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4,
                R.id.tv_leaderboard_name5
        };
        int[] scoreIds = {
                R.id.tv_leaderboard_score1,
                R.id.tv_leaderboard_score2,
                R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4,
                R.id.tv_leaderboard_score5
        };

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        for (int index = 0; index < rowIds.length; index++) {
            View row = findViewById(rowIds[index]);
            if (index >= players.size()) {
                row.setVisibility(View.GONE);
                continue;
            }

            Player player = players.get(index);
            ImageView avatar = findViewById(avatarIds[index]);
            TextView name = findViewById(nameIds[index]);
            TextView score = findViewById(scoreIds[index]);

            avatar.setImageDrawable(player.getPlayerAvatar());
            name.setText(getString(R.string.leaderboard_name_format, player.getPlayerName()));
            score.setText(String.valueOf(player.getPlayerScore()));
        }
    }
}
