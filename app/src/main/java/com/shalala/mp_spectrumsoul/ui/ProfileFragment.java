package com.shalala.mp_spectrumsoul.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.data.DatabaseHelper;
import com.shalala.mp_spectrumsoul.databinding.FragmentProfileBinding;
import com.shalala.mp_spectrumsoul.model.Post;

import java.util.List;

/**
 * Фрагмент профиля пользователя.
 */
public class ProfileFragment extends Fragment implements ProfilePostAdapter.OnProfilePostClickListener {

    private FragmentProfileBinding binding;
    private DatabaseHelper dbHelper;
    private ProfilePostAdapter adapter;
    private static final String CURRENT_USER = "SpectrumSoul User";

    public ProfileFragment() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = new DatabaseHelper(requireContext());

        binding.textProfileName.setText(CURRENT_USER);

        binding.recyclerProfilePosts.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        adapter = new ProfilePostAdapter(requireContext(), this);
        binding.recyclerProfilePosts.setAdapter(adapter);

        binding.buttonEditProfile.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Редактирование профиля пока не реализовано", Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public void onResume() {
        super.onResume();
        List<Post> userPosts = dbHelper.getPostsByAuthor(CURRENT_USER);
        adapter.setPosts(userPosts);
        int count = userPosts.size();
        int followers = 0;
        String statsLine = "Работ: " + count + "    Подписчики: " + followers;
        binding.textProfileStats.setText(statsLine);
    }

    @Override
    public void onProfilePostClick(Post post) {
        Intent intent = new Intent(requireContext(), PostDetailActivity.class);
        intent.putExtra(PostDetailActivity.EXTRA_POST_ID, post.getId());
        startActivity(intent);
    }
}

