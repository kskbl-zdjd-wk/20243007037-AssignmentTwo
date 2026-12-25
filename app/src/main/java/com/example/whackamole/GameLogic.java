package com.example.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Controls mole timing, scoring, the countdown timer and the transition to the
 * player-details screen.
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private final Handler moleHandler;
    private final Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private boolean isGameRunning;
    private final Context context;

    public GameLogic(Context context,
                     ArrayList<ImageView> moleViews,
                     TextView scoreText,
                     TextView timerText) {
        if (context == null || moleViews == null || scoreText == null || timerText == null) {
            throw new IllegalArgumentException("GameLogic requires a context, holes and labels.");
        }

        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000L);
        currentMoleIndex = -1;
        isGameRunning = false;

        moleHandler = new Handler(Looper.getMainLooper());
        random = new Random();
        moles = new ArrayList<>();

        for (int index = 0; index < moleViews.size(); index++) {
            final int holeIndex = index;
            final ImageView imageView = moleViews.get(index);
            final Mole mole = new Mole(index, imageView);
            moles.add(mole);

            imageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (!isGameRunning || currentMoleIndex != holeIndex) {
                        return;
                    }
                    Mole clickedMole = moles.get(holeIndex);
                    if (!clickedMole.isVisible()) {
                        return;
                    }

                    currentScore++;
                    updateScoreText();
                    hideMole();
                }
            });
        }

        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning || moles.isEmpty()) {
                    return;
                }

                int nextIndex;
                do {
                    nextIndex = random.nextInt(moles.size());
                } while (moles.size() > 1 && nextIndex == currentMoleIndex);

                showMole(nextIndex);
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };

        updateScoreText();
    }

    public void startGame() {
        if (isGameRunning) {
            return;
        }

        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / 1000L);
        isGameRunning = true;
        updateScoreText();
        timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));

        startMoleLoop();
        startTimer();
    }

    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }

        gameTimer = new CountDownTimer(GAME_DURATION, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                if (!isGameRunning) {
                    return;
                }
                timeRemaining = (int) ((millisUntilFinished + 999L) / 1000L);
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                if (!isGameRunning) {
                    return;
                }

                isGameRunning = false;
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
                stopMoleLoop();
                hideMole();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
                if (!(context instanceof Activity)) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                }
                context.startActivity(intent);

                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        stopMoleLoop();
        if (isGameRunning && !moles.isEmpty()) {
            moleHandler.post(moleRunnable);
        }
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    private void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }

        hideMole();
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
        mole.setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            Mole mole = moles.get(currentMoleIndex);
            mole.setVisible(false);
            mole.getImageView().setImageResource(R.drawable.img_without_mole);
        }
        currentMoleIndex = -1;
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Stops pending callbacks and the timer when the game screen is destroyed.
     */
    public void cancelGame() {
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        stopMoleLoop();
        hideMole();
    }
}

