package com.shalala.mp_spectrumsoul.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.data.DatabaseHelper;
import com.shalala.mp_spectrumsoul.databinding.ActivityCategoryFeedBinding;
import com.shalala.mp_spectrumsoul.model.Post;

import java.util.List;

/**
 * Экран ленты только по выбранной категории.
 */
public class CategoryFeedActivity extends AppCompatActivity implements PostAdapter.OnPostClickListener {

    public static final String EXTRA_CATEGORY = "extra_category";

    private ActivityCategoryFeedBinding binding;
    private DatabaseHelper dbHelper;
    private PostAdapter adapter;
    private String category;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCategoryFeedBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        category = getIntent().getStringExtra(EXTRA_CATEGORY);
        dbHelper = new DatabaseHelper(this);

        binding.recyclerCategoryFeed.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PostAdapter(this, this);
        binding.recyclerCategoryFeed.setAdapter(adapter);

        String title = getString(R.string.category_title_placeholder) + " " + mapCategoryToTitle(category);
        binding.textCategoryTitle.setText(title);
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Post> posts = dbHelper.getPostsByCategory(category);
        adapter.setPosts(posts);
    }

    @Override
    public void onPostClick(Post post) {
        Intent intent = new Intent(this, PostDetailActivity.class);
        intent.putExtra(PostDetailActivity.EXTRA_POST_ID, post.getId());
        startActivity(intent);
    }

    @Override
    public void onCategoryClick(String category) {
        // Уже на экране категории, ничего не делаем.
    }

    @Override
    public void onLikeClick(Post post) {
        boolean newLiked = !post.isLiked();
        int newLikes = post.getLikes() + (newLiked ? 1 : -1);
        if (newLikes < 0) newLikes = 0;
        post.setLiked(newLiked);
        post.setLikes(newLikes);
        dbHelper.updateLikes(post.getId(), newLikes, newLiked);
        adapter.notifyDataSetChanged();
    }

    private String mapCategoryToTitle(String category) {
        if (category == null) return "";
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
                return "";
        }
    }
}

