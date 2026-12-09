package com.staplett.showcase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.Fragment;

import com.staplett.showcase.databinding.FragmentMadLibsBinding;

import java.util.Random;

public class MadLibsFragment extends Fragment {
    private static final int CHOOSE = 0;
    private static final int ENTER_WORDS = 1;
    private static final int READ_STORY = 2;

    private FragmentMadLibsBinding binding;
    private EditText[] inputs;
    private final Random random = new Random();
    private int selectedStory = -1;
    private int stage = CHOOSE;
    private String completedStory = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMadLibsBinding.inflate(inflater, container, false);
        inputs = new EditText[]{binding.word1, binding.word2, binding.word3, binding.word4,
                binding.word5, binding.word6, binding.word7, binding.word8};

        if (savedInstanceState != null) {
            selectedStory = savedInstanceState.getInt("story", -1);
            stage = savedInstanceState.getInt("stage", CHOOSE);
            completedStory = savedInstanceState.getString("completed", "");
        }

        for (int i = 0; i < Stories.TITLES.length; i++) {
            int story = i;
            AppCompatButton choice = (AppCompatButton) inflater.inflate(
                    R.layout.story_choice, binding.storyChoices, false);
            choice.setText(Stories.TITLES[i]);
            choice.setOnClickListener(view -> chooseStory(story));
            binding.storyChoices.addView(choice);
        }

        for (int i = 0; i < inputs.length; i++) {
            inputs[i].setHint(Stories.PROMPTS[i]);
        }
        binding.lucky.setOnClickListener(view -> chooseStory(-1));
        binding.generate.setOnClickListener(view -> generate());
        binding.changeStory.setOnClickListener(view -> reset());
        binding.startOver.setOnClickListener(view -> reset());
        showStage(stage);
        return binding.getRoot();
    }

    private void chooseStory(int story) {
        selectedStory = story;
        showStage(ENTER_WORDS);
    }

    private void generate() {
        String[] words = new String[inputs.length];
        EditText firstMissing = null;
        for (int i = 0; i < inputs.length; i++) {
            words[i] = inputs[i].getText().toString().trim();
            if (words[i].isEmpty()) {
                inputs[i].setError(getString(R.string.required_word));
                if (firstMissing == null) firstMissing = inputs[i];
            } else {
                inputs[i].setError(null);
            }
        }
        if (firstMissing != null) {
            firstMissing.requestFocus();
            return;
        }

        if (selectedStory < 0) selectedStory = random.nextInt(Stories.TITLES.length);
        completedStory = Stories.build(selectedStory, words);
        hideKeyboard();
        showStage(READ_STORY);
    }

    private void reset() {
        hideKeyboard();
        for (EditText input : inputs) {
            input.setText("");
            input.setError(null);
            input.clearFocus();
        }
        selectedStory = -1;
        completedStory = "";
        showStage(CHOOSE);
    }

    private void showStage(int nextStage) {
        stage = nextStage;
        binding.selection.setVisibility(stage == CHOOSE ? View.VISIBLE : View.GONE);
        binding.inputStage.setVisibility(stage == ENTER_WORDS ? View.VISIBLE : View.GONE);
        binding.outputStage.setVisibility(stage == READ_STORY ? View.VISIBLE : View.GONE);
        if (stage == ENTER_WORDS) {
            binding.inputTitle.setText(selectedStory < 0 ? getString(R.string.random_story)
                    : Stories.TITLES[selectedStory]);
            binding.inputHelp.setText(selectedStory < 0 ? R.string.lucky_help : R.string.story_help);
        } else if (stage == READ_STORY) {
            binding.storyTitle.setText(Stories.TITLES[selectedStory]);
            binding.storyText.setText(completedStory);
        }
        binding.getRoot().scrollTo(0, 0);
    }

    private void hideKeyboard() {
        InputMethodManager keyboard = requireContext().getSystemService(InputMethodManager.class);
        keyboard.hideSoftInputFromWindow(binding.getRoot().getWindowToken(), 0);
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("story", selectedStory);
        outState.putInt("stage", stage);
        outState.putString("completed", completedStory);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        inputs = null;
        binding = null;
    }
}
