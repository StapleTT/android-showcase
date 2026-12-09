package com.staplett.showcase;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.fragment.app.Fragment;

import com.staplett.showcase.databinding.FragmentGuessNumberBinding;

import java.util.Random;

public class GuessNumberFragment extends Fragment {
    private static final int MAX_NUMBER = 100;
    private static final int MAX_STRIKES = 10;

    private final Random random = new Random();
    private FragmentGuessNumberBinding binding;
    private SharedPreferences preferences;
    private int secret;
    private int strikes;
    private int score;
    private int best;
    private int feedback = R.string.ready;
    private int roundPoints;
    private boolean lastGuessTooHigh;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGuessNumberBinding.inflate(inflater, container, false);
        preferences = requireContext().getSharedPreferences("guess_scores", Context.MODE_PRIVATE);
        best = preferences.getInt("best_round", 0);
        if (savedInstanceState != null) {
            secret = savedInstanceState.getInt("secret");
            strikes = savedInstanceState.getInt("strikes");
            score = savedInstanceState.getInt("score");
            feedback = savedInstanceState.getInt("feedback", R.string.ready);
            roundPoints = savedInstanceState.getInt("roundPoints");
            lastGuessTooHigh = savedInstanceState.getBoolean("lastGuessTooHigh");
        }
        if (secret == 0) startRound();

        binding.submit.setOnClickListener(view -> submitGuess());
        binding.guessInput.setOnEditorActionListener((view, action, event) -> {
            if (action != EditorInfo.IME_ACTION_DONE) return false;
            submitGuess();
            return true;
        });
        binding.newGame.setOnClickListener(view -> {
            score = 0;
            roundPoints = 0;
            feedback = R.string.ready;
            startRound();
            binding.guessInput.setText("");
            binding.guessInput.setError(null);
            showGame();
        });
        showGame();
        return binding.getRoot();
    }

    private void startRound() {
        secret = random.nextInt(MAX_NUMBER) + 1;
        strikes = MAX_STRIKES;
    }

    private void submitGuess() {
        if (strikes == 0) return;

        int guess;
        try {
            guess = Integer.parseInt(binding.guessInput.getText().toString().trim());
        } catch (NumberFormatException exception) {
            guess = 0;
        }
        if (guess < 1 || guess > MAX_NUMBER) {
            binding.guessInput.setError(getString(R.string.bad_guess));
            binding.guessInput.requestFocus();
            return;
        }

        if (guess == secret) {
            roundPoints = pointsForWin(strikes);
            score += roundPoints;
            if (roundPoints > best) {
                best = roundPoints;
                preferences.edit().putInt("best_round", best).apply();
            }
            feedback = R.string.win;
            startRound();
        } else {
            strikes--;
            lastGuessTooHigh = guess > secret;
            if (strikes == 0) {
                feedback = R.string.loss;
            } else {
                feedback = lastGuessTooHigh ? R.string.too_high : R.string.too_low;
            }
        }
        binding.guessInput.setError(null);
        binding.guessInput.setText("");
        InputMethodManager keyboard = requireContext().getSystemService(InputMethodManager.class);
        keyboard.hideSoftInputFromWindow(binding.getRoot().getWindowToken(), 0);
        binding.guessInput.clearFocus();
        showGame();
    }

    static int pointsForWin(int remainingStrikes) {
        return 50 + 5 * remainingStrikes;
    }

    private void showGame() {
        binding.strikes.setText(getString(R.string.strikes, strikes));
        binding.strikeBar.setProgressCompat(strikes, true);
        binding.score.setText(getString(R.string.score, score));
        binding.best.setText(getString(R.string.best, best));
        binding.feedback.setText(feedback);
        binding.guessInput.setEnabled(strikes > 0);
        binding.submit.setEnabled(strikes > 0);

        int icon = 0;
        if (feedback == R.string.win) {
            icon = R.drawable.ic_win;
            binding.roundDetail.setText(getResources().getQuantityString(
                    R.plurals.win_detail, roundPoints, roundPoints));
        } else if (feedback == R.string.loss) {
            icon = R.drawable.ic_lose;
            binding.roundDetail.setText(getString(R.string.loss_detail,
                    getString(lastGuessTooHigh ? R.string.too_high : R.string.too_low), secret));
        }
        binding.feedback.setCompoundDrawablesRelativeWithIntrinsicBounds(icon, 0, 0, 0);
        binding.roundDetail.setVisibility(icon == 0 ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("secret", secret);
        outState.putInt("strikes", strikes);
        outState.putInt("score", score);
        outState.putInt("feedback", feedback);
        outState.putInt("roundPoints", roundPoints);
        outState.putBoolean("lastGuessTooHigh", lastGuessTooHigh);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
