package com.shalala.mp_spectrumsoul.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.shalala.mp_spectrumsoul.model.Post;

import java.util.ArrayList;
import java.util.List;

/**
 * SQLiteOpenHelper для хранения постов.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "spectrumsoul.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_POSTS = "posts";

    public static final String COL_ID = "id";
    public static final String COL_IMAGE_URL = "imageUrl";
    public static final String COL_IMAGE_COLOR = "imageColor";
    public static final String COL_DESCRIPTION = "description";
    public static final String COL_CATEGORY = "category";
    public static final String COL_AUTHOR = "author";
    public static final String COL_LIKES = "likes";
    public static final String COL_IS_LIKED = "isLiked";
    public static final String COL_TIMESTAMP = "timestamp";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_POSTS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_IMAGE_URL + " TEXT, "
                + COL_IMAGE_COLOR + " INTEGER, "
                + COL_DESCRIPTION + " TEXT, "
                + COL_CATEGORY + " TEXT, "
                + COL_AUTHOR + " TEXT, "
                + COL_LIKES + " INTEGER, "
                + COL_IS_LIKED + " INTEGER, "
                + COL_TIMESTAMP + " INTEGER"
                + ");";
        db.execSQL(createTable);

        insertInitialPosts(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_POSTS);
        onCreate(db);
    }

    /**
     * Вставка стартовых тестовых постов при первом запуске.
     */
    private void insertInitialPosts(SQLiteDatabase db) {
        long now = System.currentTimeMillis();

        insertPostInternal(db, null, 0xFFFF6F61, "Цифровой портрет с ярким светом",
                "digital", "Alice", 12, 0, now - 100000);

        insertPostInternal(db, null, 0xFF4A90E2, "Традиционная акварельная иллюстрация",
                "traditional", "Bob", 8, 0, now - 200000);

        insertPostInternal(db, null, 0xFF7ED321, "Быстрый скетч персонажа",
                "sketch", "SpectrumSoul User", 5, 0, now - 300000);

        insertPostInternal(db, null, 0xFFF8E71C, "3D-рендер космического корабля",
                "3d", "Charlie", 20, 0, now - 400000);

        // Дополнительные посты для демонстрации в ленте и профиле
        insertPostInternal(db, null, 0xFF9B59B6, "Эксперимент с цветом и формой",
                "digital", "SpectrumSoul User", 15, 0, now - 500000);

        insertPostInternal(db, null, 0xFF03A9F4, "Скетч городского пейзажа маркером",
                "sketch", "SpectrumSoul User", 3, 0, now - 600000);

        insertPostInternal(db, null, 0xFF8BC34A, "Минималистичная 3D-сцена с кубами",
                "3d", "Dana", 11, 0, now - 700000);

        insertPostInternal(db, null, 0xFFFFC107, "Тёплая традиционная зарисовка на крафте",
                "traditional", "SpectrumSoul User", 9, 0, now - 800000);
    }

    private void insertPostInternal(SQLiteDatabase db, String imageUrl, int color,
                                    String description, String category, String author,
                                    int likes, int isLiked, long timestamp) {
        ContentValues values = new ContentValues();
        values.put(COL_IMAGE_URL, imageUrl);
        values.put(COL_IMAGE_COLOR, color);
        values.put(COL_DESCRIPTION, description);
        values.put(COL_CATEGORY, category);
        values.put(COL_AUTHOR, author);
        values.put(COL_LIKES, likes);
        values.put(COL_IS_LIKED, isLiked);
        values.put(COL_TIMESTAMP, timestamp);
        db.insert(TABLE_POSTS, null, values);
    }

    public long insertPost(Post post) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_IMAGE_URL, post.getImageUrl());
        values.put(COL_IMAGE_COLOR, post.getImageColor());
        values.put(COL_DESCRIPTION, post.getDescription());
        values.put(COL_CATEGORY, post.getCategory());
        values.put(COL_AUTHOR, post.getAuthor());
        values.put(COL_LIKES, post.getLikes());
        values.put(COL_IS_LIKED, post.isLiked() ? 1 : 0);
        values.put(COL_TIMESTAMP, post.getTimestamp());
        return db.insert(TABLE_POSTS, null, values);
    }

    public List<Post> getAllPosts() {
        List<Post> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_POSTS, null, null, null, null, null,
                COL_TIMESTAMP + " DESC");

        if (cursor != null) {
            while (cursor.moveToNext()) {
                result.add(cursorToPost(cursor));
            }
            cursor.close();
        }
        return result;
    }

    public List<Post> getPostsByCategory(String category) {
        List<Post> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_POSTS, null,
                COL_CATEGORY + "=?",
                new String[]{category},
                null, null,
                COL_TIMESTAMP + " DESC");

        if (cursor != null) {
            while (cursor.moveToNext()) {
                result.add(cursorToPost(cursor));
            }
            cursor.close();
        }
        return result;
    }

    public List<Post> getPostsByAuthor(String author) {
        List<Post> result = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_POSTS, null,
                COL_AUTHOR + "=?",
                new String[]{author},
                null, null,
                COL_TIMESTAMP + " DESC");

        if (cursor != null) {
            while (cursor.moveToNext()) {
                result.add(cursorToPost(cursor));
            }
            cursor.close();
        }
        return result;
    }

    public Post getPostById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_POSTS, null,
                COL_ID + "=?",
                new String[]{String.valueOf(id)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Post post = cursorToPost(cursor);
            cursor.close();
            return post;
        }

        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public void updateLikes(int postId, int likes, boolean isLiked) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_LIKES, likes);
        values.put(COL_IS_LIKED, isLiked ? 1 : 0);
        db.update(TABLE_POSTS, values, COL_ID + "=?", new String[]{String.valueOf(postId)});
    }

    private Post cursorToPost(Cursor cursor) {
        Post post = new Post();
        post.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)));
        post.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE_URL)));
        post.setImageColor(cursor.getInt(cursor.getColumnIndexOrThrow(COL_IMAGE_COLOR)));
        post.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPTION)));
        post.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY)));
        post.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTHOR)));
        post.setLikes(cursor.getInt(cursor.getColumnIndexOrThrow(COL_LIKES)));
        post.setLiked(cursor.getInt(cursor.getColumnIndexOrThrow(COL_IS_LIKED)) == 1);
        post.setTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow(COL_TIMESTAMP)));
        return post;
    }
}

