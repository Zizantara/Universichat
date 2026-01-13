package com.gokil.universichat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvPosts;
    private PostAdapter adapter;
    private List<PostModel> postList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi RecyclerView
        rvPosts = findViewById(R.id.rvPosts);
        rvPosts.setLayoutManager(new LinearLayoutManager(this));

        // Data Simulasi sesuai mockup
        postList = new ArrayList<>();
        postList.add(new PostModel("Anonim#667", "Lomen lorem kisad kakm nila slou djaiw laosdu kaueb aksid askjdie"));
        postList.add(new PostModel("Anonim#667", "Lomen lorem kisad kakm nila slou djaiw laosdu kaueb aksid askjdie"));
        postList.add(new PostModel("Anonim#667", "Lomen lorem kisad kakm nila slou djaiw laosdu kaueb aksid askjdie"));

        // Set Adapter
        adapter = new PostAdapter(postList);
        rvPosts.setAdapter(adapter);

        // Tombol Notifikasi
        ImageButton btnNotification = findViewById(R.id.btnNotification);
        btnNotification.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Notifikasi diklik", Toast.LENGTH_SHORT).show()
        );

        // Bottom Nav setup agar icon tidak abu-abu
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setItemIconTintList(null);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_stats) { // Pastikan ID ini sesuai dengan bottom_menu.xml
                // Buka Polling Activity
                startActivity(new Intent(MainActivity.this, PollingActivity.class));
                return false; // Return false agar tidak berubah highlight di halaman Home
            } else if (id == R.id.nav_add) {
                // --- TAMBAHAN BARU ---
                startActivity(new Intent(MainActivity.this, CreatePostActivity.class));
                return false;
            } else if (id == R.id.nav_chat) {
                startActivity(new Intent(MainActivity.this, ChatListActivity.class));
                return false;
            } else if (id == R.id.nav_profile) {
                // Membuka halaman Profile
                startActivity(new Intent(this, ProfileActivity.class));
                // Jangan lupa finish() jika bukan dari MainActivity agar tidak menumpuk history
                
                return true;
            }

            return true;
        });
    }
}