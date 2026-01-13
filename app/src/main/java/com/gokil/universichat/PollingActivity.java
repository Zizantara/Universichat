package com.gokil.universichat;

import android.content.Intent; // Pastikan ada import ini
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class PollingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_polling);

        // --- 1. Tombol Kembali (Panah Atas) ---
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // --- 2. Setup RecyclerView (Data Polling) ---
        RecyclerView rvPolling = findViewById(R.id.rvPolling);
        rvPolling.setLayoutManager(new LinearLayoutManager(this));

        List<PollModel> dataList = new ArrayList<>();
        dataList.add(new PollModel("Apa makanan kantin favoritmu?"));
        dataList.add(new PollModel("Liburan semester enaknya kemana?"));

        PollAdapter adapter = new PollAdapter(dataList);
        rvPolling.setAdapter(adapter);

        // --- 3. Setup Navigasi Bawah (LOGIKA BARU DI SINI) ---
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavFake);
        bottomNav.setItemIconTintList(null);

        // Agar icon 'Chart' menyala saat halaman ini dibuka
        bottomNav.setSelectedItemId(R.id.nav_stats);

        // Listener untuk menangani klik tombol
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                // KASUS 1: Tombol Home diklik
                // Kita kembali ke MainActivity
                Intent intent = new Intent(PollingActivity.this, MainActivity.class);
                // Flag ini agar tidak menumpuk halaman baru, tapi kembali ke yang sudah ada
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // Tutup halaman polling
                return true;
            } else if (id == R.id.nav_add) {
                // --- TAMBAHAN BARU ---
                startActivity(new Intent(PollingActivity.this, CreatePostActivity.class));
                finish(); // Tutup polling saat pindah ke create post
                return true;
            } else if (id == R.id.nav_chat) {
                startActivity(new Intent(PollingActivity.this, ChatListActivity.class));
                finish(); // Tutup polling saat pindah
                return true;
            } else if (id == R.id.nav_profile) {
                // Pindah ke Profile
                startActivity(new Intent(this, ProfileActivity.class));
                finish(); // Langsung panggil finish() tanpa if
                return true;

            } else if (id == R.id.nav_stats) {
                // KASUS 2: Tombol Stats diklik (Sedang aktif)
                return true;
            }

            return false;
        });
    }
}