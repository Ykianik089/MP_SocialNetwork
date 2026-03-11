package com.shalala.mp_spectrumsoul.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.shalala.mp_spectrumsoul.R;
import com.shalala.mp_spectrumsoul.model.Post;

import java.util.ArrayList;
import java.util.List;

/**
 * Адаптер ленты постов.
 */
public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    public interface OnPostClickListener {
        void onPostClick(Post post);

        void onCategoryClick(String category);

        void onLikeClick(Post post);
    }

    private final Context context;
    private final OnPostClickListener listener;
    private List<Post> posts = new ArrayList<>();

    public PostAdapter(Context context, OnPostClickListener listener) {
        this.context = context;
        this.listener = listener;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post post = posts.get(position);

        holder.imagePost.setBackgroundColor(post.getImageColor());
        holder.textAuthor.setText(post.getAuthor());
        holder.textDescription.setText(post.getDescription());
        holder.chipCategory.setText(mapCategoryToTitle(post.getCategory()));
        holder.textLikes.setText(String.valueOf(post.getLikes()));

        if (post.isLiked()) {
            holder.imageLike.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            holder.imageLike.setImageResource(android.R.drawable.btn_star_big_off);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPostClick(post);
            }
        });

        holder.chipCategory.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoryClick(post.getCategory());
            }
        });

        holder.imageLike.setOnClickListener(v -> {
            if (listener != null) {
                listener.onLikeClick(post);
            }
        });
    }

    @Override
    public int getItemCount() {
        return posts.size();
    }

    private String mapCategoryToTitle(String category) {
        switch (category) {
            case "digital":
                return context.getString(R.string.chip_digital);
            case "traditional":
                return context.getString(R.string.chip_traditional);
            case "sketch":
                return context.getString(R.string.chip_sketch);
            case "3d":
                return context.getString(R.string.chip_3d);
            default:
                return context.getString(R.string.chip_all);
        }
    }

    static class PostViewHolder extends RecyclerView.ViewHolder {

        ImageView imagePost;
        TextView textAuthor;
        TextView textDescription;
        Chip chipCategory;
        ImageView imageLike;
        TextView textLikes;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            imagePost = itemView.findViewById(R.id.image_post);
            textAuthor = itemView.findViewById(R.id.text_author);
            textDescription = itemView.findViewById(R.id.text_description);
            chipCategory = itemView.findViewById(R.id.chip_category);
            imageLike = itemView.findViewById(R.id.image_like);
            textLikes = itemView.findViewById(R.id.text_likes);
        }
    }
}

