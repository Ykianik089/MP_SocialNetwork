package com.shalala.mp_spectrumsoul.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.model.Post;

import java.util.ArrayList;
import java.util.List;

/**
 * Адаптер сетки работ в профиле.
 */
public class ProfilePostAdapter extends RecyclerView.Adapter<ProfilePostAdapter.ProfilePostViewHolder> {

    public interface OnProfilePostClickListener {
        void onProfilePostClick(Post post);
    }

    private final Context context;
    private final OnProfilePostClickListener listener;
    private List<Post> posts = new ArrayList<>();

    public ProfilePostAdapter(Context context, OnProfilePostClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProfilePostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_profile_post, parent, false);
        return new ProfilePostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfilePostViewHolder holder, int position) {
        Post post = posts.get(position);
        holder.image.setBackgroundColor(post.getImageColor());
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onProfilePostClick(post);
            }
        });
    }

    @Override
    public int getItemCount() {
        return posts.size();
    }

    static class ProfilePostViewHolder extends RecyclerView.ViewHolder {

        ImageView image;

        public ProfilePostViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image_profile_post);
        }
    }
}

