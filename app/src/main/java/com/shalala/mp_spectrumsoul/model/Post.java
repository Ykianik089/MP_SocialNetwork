package com.shalala.mp_spectrumsoul.model;

/**
 * Модель поста художника.
 */
public class Post {
    private int id;
    private String imageUrl;
    private int imageColor;
    private String description;
    private String category;
    private String author;
    private int likes;
    private boolean isLiked;
    private long timestamp;

    public Post() {
    }

    public Post(int id, String imageUrl, int imageColor, String description,
                String category, String author, int likes, boolean isLiked, long timestamp) {
        this.id = id;
        this.imageUrl = imageUrl;
        this.imageColor = imageColor;
        this.description = description;
        this.category = category;
        this.author = author;
        this.likes = likes;
        this.isLiked = isLiked;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getImageColor() {
        return imageColor;
    }

    public void setImageColor(int imageColor) {
        this.imageColor = imageColor;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public boolean isLiked() {
        return isLiked;
    }

    public void setLiked(boolean liked) {
        isLiked = liked;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}

