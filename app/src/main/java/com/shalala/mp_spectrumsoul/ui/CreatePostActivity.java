package com.shalala.mp_spectrumsoul.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.data.DatabaseHelper;
import com.shalala.mp_spectrumsoul.databinding.ActivityCreatePostBinding;
import com.shalala.mp_spectrumsoul.model.Post;

/**
 * Активность создания нового поста.
 */
public class CreatePostActivity extends AppCompatActivity {

    private ActivityCreatePostBinding binding;
    private DatabaseHelper dbHelper;

    private String[] categoryTitles;
    private final String[] categoryCodes = {"digital", "traditional", "sketch", "3d"};
    private final String[] colorTitles = {"Красный", "Синий", "Зелёный", "Жёлтый", "Фиолетовый"};
    private int[] colorValues;

    private static final String CURRENT_USER = "SpectrumSoul User";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreatePostBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);

        setupSpinners();

        binding.buttonPublish.setOnClickListener(v -> onPublish());
    }

    private void setupSpinners() {
        categoryTitles = new String[]{
                getString(R.string.chip_digital),
                getString(R.string.chip_traditional),
                getString(R.string.chip_sketch),
                getString(R.string.chip_3d)
        };

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categoryTitles
        );
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(categoryAdapter);

        colorValues = new int[]{
                getColor(R.color.art_red),
                getColor(R.color.art_blue),
                getColor(R.color.art_green),
                getColor(R.color.art_yellow),
                getColor(R.color.art_purple)
        };

        ArrayAdapter<String> colorAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                colorTitles
        );
        colorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerColor.setAdapter(colorAdapter);
    }

    private void onPublish() {
        String description = binding.editDescription.getText().toString().trim();
        if (description.isEmpty()) {
            Toast.makeText(this, "Введите описание", Toast.LENGTH_SHORT).show();
            return;
        }

        int categoryPosition = binding.spinnerCategory.getSelectedItemPosition();
        String categoryCode = categoryCodes[categoryPosition];

        int colorPosition = binding.spinnerColor.getSelectedItemPosition();
        int color = colorValues[colorPosition];

        long now = System.currentTimeMillis();

        Post post = new Post();
        post.setImageUrl(null);
        post.setImageColor(color);
        post.setDescription(description);
        post.setCategory(categoryCode);
        post.setAuthor(CURRENT_USER);
        post.setLikes(0);
        post.setLiked(false);
        post.setTimestamp(now);

        dbHelper.insertPost(post);

        Toast.makeText(this, "Пост опубликован", Toast.LENGTH_SHORT).show();
        finish();
    }
}

