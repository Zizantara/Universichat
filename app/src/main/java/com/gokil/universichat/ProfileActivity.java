package com.gokil.universichat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 1. Tombol Kembali
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // 2. Setup RecyclerView (Postingan User)
        RecyclerView rvUserPosts = findViewById(R.id.rvUserPosts);
        rvUserPosts.setLayoutManager(new LinearLayoutManager(this));

        // Data Dummy Postingan User Sendiri
        List<PostModel> myPosts = new ArrayList<>();
        myPosts.add(new PostModel("Anonim#7323", "Lorem ipsum dolor emet amot sloek dpaek"));
        myPosts.add(new PostModel("Anonim#7323", "Postingan kedua saya nih!"));
        myPosts.add(new PostModel("Anonim#7323", "Lagi belajar Android Studio, seru banget!"));

        PostAdapter adapter = new PostAdapter(myPosts);
        rvUserPosts.setAdapter(adapter);

        // 3. Setup Navigasi Bawah
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavFake);
        bottomNav.setItemIconTintList(null);

        // Highlight icon 'Profile'
        bottomNav.setSelectedItemId(R.id.nav_profile);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                // Ke Beranda
                Intent intent = new Intent(this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return true;

            } else if (id == R.id.nav_stats) {
                // Ke Polling
                startActivity(new Intent(this, PollingActivity.class));
                finish();
                return true;

            } else if (id == R.id.nav_add) {
                // Ke Create Post
                startActivity(new Intent(this, CreatePostActivity.class));
                finish();
                return true;

            } else if (id == R.id.nav_chat) {
                // Ke Chat
                startActivity(new Intent(this, ChatListActivity.class));
                finish();
                return true;

            } else if (id == R.id.nav_profile) {
                // Sedang di halaman ini
                return true;
            }
            return false;
        });
    }
}