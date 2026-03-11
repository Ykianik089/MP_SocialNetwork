package com.shalala.mp_spectrumsoul.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.android.material.chip.ChipGroup;
import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.data.DatabaseHelper;
import com.shalala.mp_spectrumsoul.databinding.FragmentFeedBinding;
import com.shalala.mp_spectrumsoul.model.Post;

import java.util.List;

/**
 * Фрагмент ленты постов.
 */
public class FeedFragment extends Fragment implements PostAdapter.OnPostClickListener {

    private FragmentFeedBinding binding;
    private DatabaseHelper dbHelper;
    private PostAdapter adapter;
    private String currentCategoryFilter = "all";

    public FeedFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentFeedBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = new DatabaseHelper(requireContext());

        binding.recyclerFeed.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new PostAdapter(requireContext(), this);
        binding.recyclerFeed.setAdapter(adapter);

        setupChips(binding.chipGroupCategories);
    }

    @Override
    public void onResume() {
        super.onResume();
        loadPosts();
    }

    private void setupChips(ChipGroup chipGroup) {
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                currentCategoryFilter = "all";
            } else {
                int id = checkedIds.get(0);
                if (id == R.id.chip_all) {
                    currentCategoryFilter = "all";
                } else if (id == R.id.chip_digital) {
                    currentCategoryFilter = "digital";
                } else if (id == R.id.chip_traditional) {
                    currentCategoryFilter = "traditional";
                } else if (id == R.id.chip_sketch) {
                    currentCategoryFilter = "sketch";
                } else if (id == R.id.chip_3d) {
                    currentCategoryFilter = "3d";
                }
            }
            loadPosts();
        });
    }

    private void loadPosts() {
        List<Post> posts;
        if ("all".equals(currentCategoryFilter)) {
            posts = dbHelper.getAllPosts();
        } else {
            posts = dbHelper.getPostsByCategory(currentCategoryFilter);
        }
        adapter.setPosts(posts);
    }

    @Override
    public void onPostClick(Post post) {
        Intent intent = new Intent(requireContext(), PostDetailActivity.class);
        intent.putExtra(PostDetailActivity.EXTRA_POST_ID, post.getId());
        startActivity(intent);
    }

    @Override
    public void onCategoryClick(String category) {
        Intent intent = new Intent(requireContext(), CategoryFeedActivity.class);
        intent.putExtra(CategoryFeedActivity.EXTRA_CATEGORY, category);
        startActivity(intent);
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
}

