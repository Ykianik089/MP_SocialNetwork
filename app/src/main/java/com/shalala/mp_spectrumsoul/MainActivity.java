package com.shalala.mp_spectrumsoul;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.shalala.mp_spectrumsoul.databinding.ActivityMainBinding;
import com.shalala.mp_spectrumsoul.ui.CreatePostActivity;
import com.shalala.mp_spectrumsoul.ui.FeedFragment;
import com.shalala.mp_spectrumsoul.ui.ProfileFragment;

/**
 * Главная активность с BottomNavigationView.
 * Управляет тремя основными разделами: лента, создание поста, профиль.
 */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView bottomNavigationView = binding.bottomNavigation;

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.navigation_feed) {
                openFragment(new FeedFragment());
                return true;
            } else if (id == R.id.navigation_create) {
                // Средняя вкладка открывает экран создания поста
                startActivity(new Intent(this, CreatePostActivity.class));
                // Не оставляем её выбранной, возвращаемся к ленте
                bottomNavigationView.setSelectedItemId(R.id.navigation_feed);
                return false;
            } else if (id == R.id.navigation_profile) {
                openFragment(new ProfileFragment());
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_feed);
            openFragment(new FeedFragment());
        }
    }

    private void openFragment(@NonNull Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_fragment_container, fragment)
                .commit();
    }
}