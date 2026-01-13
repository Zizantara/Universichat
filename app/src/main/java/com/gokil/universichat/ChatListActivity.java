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

public class ChatListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_list);

        // 1. Tombol Kembali
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // 2. Setup RecyclerView Chat
        RecyclerView rvChatList = findViewById(R.id.rvChatList);
        rvChatList.setLayoutManager(new LinearLayoutManager(this));

        List<ChatModel> chatList = new ArrayList<>();
        // Data Dummy sesuai mockup
        chatList.add(new ChatModel("Anonim#4653", "Halo, boleh kenalan?", R.drawable.ic_profile));
        chatList.add(new ChatModel("Anonim#1234", "Tugas kalkulus susah banget ya", R.drawable.ic_profile));
        chatList.add(new ChatModel("Anonim#9999", "Info kosan dekat kampus dong", R.drawable.ic_profile));
        chatList.add(new ChatModel("Anonim#0001", "Ada yang jual buku bekas?", R.drawable.ic_profile));

        ChatAdapter adapter = new ChatAdapter(chatList);
        rvChatList.setAdapter(adapter);

        // 3. Setup Navigasi Bawah
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavFake);
        bottomNav.setItemIconTintList(null);

        // Tandai icon 'Chat' sebagai yang aktif
        bottomNav.setSelectedItemId(R.id.nav_chat);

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
                // Ke Tambah Postingan
                startActivity(new Intent(this, CreatePostActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                // Pindah ke Profile
                startActivity(new Intent(this, ProfileActivity.class));
                finish(); // Langsung panggil finish() tanpa if
                return true;

            } else if (id == R.id.nav_chat) {
                // Sedang di halaman ini
                return true;
            }
            return false;
        });
    }
}