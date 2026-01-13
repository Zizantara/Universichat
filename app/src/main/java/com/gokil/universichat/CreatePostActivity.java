package com.gokil.universichat;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class CreatePostActivity extends AppCompatActivity {

    private ImageView imgPreview;
    private ActivityResultLauncher<String> galleryLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);

        // --- 1. Inisialisasi UI ---
        ImageButton btnBack = findViewById(R.id.btnBack);
        Button btnAddImage = findViewById(R.id.btnAddImage);
        Button btnSend = findViewById(R.id.btnSend);
        imgPreview = findViewById(R.id.imgPreview);
        EditText etPostContent = findViewById(R.id.etPostContent);
        Button btnAddPoll = findViewById(R.id.btnAddPoll);

        // --- 2. Setup Back Button ---
        btnBack.setOnClickListener(v -> finish()); // Kembali ke halaman sebelumnya

        // --- 3. Logika Galeri (Ambil Gambar) ---
        // Setup launcher untuk menangkap hasil pemilihan gambar
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        // Tampilkan gambar yang dipilih di ImageView
                        imgPreview.setVisibility(View.VISIBLE);
                        imgPreview.setImageURI(uri);
                    }
                }
        );

        // Aksi tombol "Tambahkan Gambar"
        btnAddImage.setOnClickListener(v -> {
            galleryLauncher.launch("image/*"); // Buka galeri filter gambar
        });

        // --- 4. Tombol Kirim ---
        btnSend.setOnClickListener(v -> {
            String content = etPostContent.getText().toString();
            if (content.isEmpty()) {
                Toast.makeText(this, "Tulis sesuatu dulu!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Postingan terkirim!", Toast.LENGTH_SHORT).show();
                finish(); // Tutup halaman dan kembali ke Home
            }
        });

        // Tombol Polling (Hanya Toast dulu)
        btnAddPoll.setOnClickListener(v ->
                Toast.makeText(this, "Fitur Polling akan segera hadir", Toast.LENGTH_SHORT).show()
        );

        // --- 5. Navigasi Bawah ---
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavFake);
        bottomNav.setItemIconTintList(null);
        bottomNav.setSelectedItemId(R.id.nav_add); // Highlight icon (+)

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                // Ke Beranda (MainActivity)
                Intent intent = new Intent(this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return true;

            } else if (id == R.id.nav_stats) {
                // Ke Halaman Polling (PollingActivity)
                Intent intent = new Intent(this, PollingActivity.class);
                startActivity(intent);
                finish(); // Tutup halaman Create Post
                return true;
                // Tambahkan di dalam setOnItemSelectedListener
            } else if (id == R.id.nav_chat) {
                startActivity(new Intent(this, ChatListActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                // Pindah ke Profile
                startActivity(new Intent(this, ProfileActivity.class));
                finish(); // Langsung panggil finish() tanpa if
                return true;

            } else if (id == R.id.nav_add) {
                // Sedang di halaman ini
                return true;
            }
            return false;
        });
    }
}