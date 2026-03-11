package com.shalala.mp_spectrumsoul.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.data.DatabaseHelper;
import com.shalala.mp_spectrumsoul.databinding.ActivityPostDetailBinding;
import com.shalala.mp_spectrumsoul.model.Post;

/**
 * Экран детального просмотра поста.
 */
public class PostDetailActivity extends AppCompatActivity {

    public static final String EXTRA_POST_ID = "extra_post_id";

    private ActivityPostDetailBinding binding;
    private DatabaseHelper dbHelper;
    private Post post;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPostDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);

        int postId = getIntent().getIntExtra(EXTRA_POST_ID, -1);
        if (postId != -1) {
            post = dbHelper.getPostById(postId);
        }

        if (post == null) {
            finish();
            return;
        }

        bindPost();

        binding.buttonDetailBack.setOnClickListener(v -> finish());

        binding.imageDetailLike.setOnClickListener(v -> toggleLike());
    }

    private void bindPost() {
        binding.imageDetail.setBackgroundColor(post.getImageColor());
        binding.textDetailAuthor.setText(post.getAuthor());
        binding.textDetailCategory.setText(mapCategoryToTitle(post.getCategory()));
        binding.textDetailDescription.setText(post.getDescription());
        binding.textDetailLikes.setText(String.valueOf(post.getLikes()));

        if (post.isLiked()) {
            binding.imageDetailLike.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            binding.imageDetailLike.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }

    private String mapCategoryToTitle(String category) {
        switch (category) {
            case "digital":
                return getString(R.string.chip_digital);
            case "traditional":
                return getString(R.string.chip_traditional);
            case "sketch":
                return getString(R.string.chip_sketch);
            case "3d":
                return getString(R.string.chip_3d);
            default:
                return getString(R.string.chip_all);
        }
    }

    private void toggleLike() {
        boolean newLiked = !post.isLiked();
        int newLikes = post.getLikes() + (newLiked ? 1 : -1);
        if (newLikes < 0) newLikes = 0;

        post.setLiked(newLiked);
        post.setLikes(newLikes);

        dbHelper.updateLikes(post.getId(), newLikes, newLiked);
        bindPost();
    }
}

