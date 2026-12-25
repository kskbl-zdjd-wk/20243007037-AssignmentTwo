package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Collects the player's name and avatar colour after a game.
 */
public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_FINAL_SCORE =
            "com.example.whackamole.extra.FINAL_SCORE";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);
        leaderboardInstance = Leaderboard.getInstance();

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
    }

    /**
     * Submits the current result when the XML-bound Submit button is pressed.
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.error_name_required, Toast.LENGTH_SHORT).show();
            et_playername.requestFocus();
            return;
        }

        int selectedAvatar = rg_avatar.getCheckedRadioButtonId();
        Drawable avatar = getSelectedAvatar(selectedAvatar);
        if (avatar == null) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(PlayerActivity.this, LeaderboardActivity.class));
        finish();
    }

    private Drawable getSelectedAvatar(int selectedAvatar) {
        int drawableId;

        if (selectedAvatar == R.id.rb_grey) {
            drawableId = R.drawable.img_grey_mole;
        } else if (selectedAvatar == R.id.rb_blue) {
            drawableId = R.drawable.img_blue_mole;
        } else if (selectedAvatar == R.id.rb_orange) {
            drawableId = R.drawable.img_orange_mole;
        } else if (selectedAvatar == R.id.rb_green) {
            drawableId = R.drawable.img_green_mole;
        } else if (selectedAvatar == R.id.rb_purple) {
            drawableId = R.drawable.img_purple_mole;
        } else if (selectedAvatar == R.id.rb_pink) {
            drawableId = R.drawable.img_pink_mole;
        } else {
            return null;
        }

        return ContextCompat.getDrawable(this, drawableId);
    }
}

