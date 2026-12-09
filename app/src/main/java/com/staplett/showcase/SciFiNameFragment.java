package com.staplett.showcase;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import com.staplett.showcase.databinding.FragmentSciFiNameBinding;

public class SciFiNameFragment extends Fragment {
    private int generationCount;
    private String generatedName = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        FragmentSciFiNameBinding binding = FragmentSciFiNameBinding.inflate(inflater, container, false);
        if (savedInstanceState != null) {
            generationCount = savedInstanceState.getInt("generationCount");
            generatedName = savedInstanceState.getString("generatedName", "");
        }
        if (!generatedName.isEmpty()) {
            binding.result.setText(generatedName);
            binding.result.setVisibility(View.VISIBLE);
        }
        binding.generate.setOnClickListener(view -> generate(binding));
        return binding.getRoot();
    }

    private void generate(FragmentSciFiNameBinding binding) {
        EditText[] inputs = {binding.firstName, binding.lastName, binding.city, binding.school,
                binding.petOrFood, binding.siblingOrCharacter};
        int[] minimumLengths = {2, 3, 2, 3, 1, 1};
        String[] values = new String[inputs.length];
        EditText firstInvalid = null;

        for (int i = 0; i < inputs.length; i++) {
            values[i] = inputs[i].getText().toString().trim();
            if (values[i].codePointCount(0, values[i].length()) < minimumLengths[i]) {
                int minimum = minimumLengths[i];
                inputs[i].setError(getResources().getQuantityString(
                        R.plurals.minimum_length, minimum, minimum));
                if (firstInvalid == null) firstInvalid = inputs[i];
            } else {
                inputs[i].setError(null);
            }
        }
        if (firstInvalid != null) {
            firstInvalid.requestFocus();
            return;
        }

        generationCount++;
        generatedName = SciFiNameGenerator.generate(values, generationCount);
        binding.result.setText(generatedName);
        binding.result.setVisibility(View.VISIBLE);
        InputMethodManager keyboard = requireContext().getSystemService(InputMethodManager.class);
        keyboard.hideSoftInputFromWindow(binding.getRoot().getWindowToken(), 0);
        binding.getRoot().smoothScrollTo(0, 0);
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("generationCount", generationCount);
        outState.putString("generatedName", generatedName);
    }
}
