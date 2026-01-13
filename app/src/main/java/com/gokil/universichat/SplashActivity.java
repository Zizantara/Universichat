package com.gokil.universichat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.hbb20.CountryCodePicker;

import java.util.List;
import java.util.Locale;

public class SplashActivity extends AppCompatActivity {

    private TextView txtStatus;
    private ImageView imgFlag;
    private CountryCodePicker ccp;
    private FusedLocationProviderClient fusedLocationClient;
    private final AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
    private boolean isLocationFound = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        txtStatus = findViewById(R.id.txtStatus);
        imgFlag = findViewById(R.id.imgFlag);
        ccp = new CountryCodePicker(this);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        fadeIn.setDuration(800);

        // FRAME 1 & 2: Start Sequence
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            updateTextSmooth("Searching Location...");
            checkLocationPermission();
        }, 1200);

        // TIMEOUT SAFETY: Jika dalam 10 detik lokasi tidak ketemu, paksa lanjut (Fallback)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (!isLocationFound) {
                showFrame3("ID", "Indonesia (Default)");
            }
        }, 10000);
    }

    private void checkLocationPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            }, 101);
        } else {
            detectActualLocation();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
            // Apapun pilihannya (izinkan/tolak), deteksi lokasi atau gunakan fallback
            detectActualLocation();
        }
    }

    private void detectActualLocation() {
        // Cek izin lagi untuk keamanan kode
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            showFallback();
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
            if (location != null) {
                new Thread(() -> { // Gunakan thread agar tidak membekukan UI saat Geocoding
                    try {
                        Geocoder geocoder = new Geocoder(SplashActivity.this, Locale.getDefault());
                        List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);

                        if (addresses != null && !addresses.isEmpty()) {
                            String countryCode = addresses.get(0).getCountryCode();
                            String countryName = addresses.get(0).getCountryName();

                            runOnUiThread(() -> {
                                isLocationFound = true;
                                showFrame3(countryCode, countryName);
                            });
                        } else {
                            runOnUiThread(this::showFallback);
                        }
                    } catch (Exception e) {
                        runOnUiThread(this::showFallback);
                    }
                }).start();
            } else {
                showFallback();
            }
        }).addOnFailureListener(e -> showFallback());
    }

    private void showFrame3(String code, String name) {
        if (isFinishing()) return;

        ccp.setCountryForNameCode(code);
        imgFlag.setImageResource(ccp.getSelectedCountryFlagResourceId());
        imgFlag.setVisibility(View.VISIBLE);
        imgFlag.startAnimation(fadeIn);

        updateTextSmooth(name);
        showFrame4(code);
    }

    private void showFrame4(String code) {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            imgFlag.animate().alpha(0f).setDuration(500);
            updateTextSmooth(getWelcomeMessage(code));
            navigateToMain();
        }, 2000);
    }

    private String getWelcomeMessage(String code) {
        if (code == null) return "Hello, Welcome";
        switch (code.toUpperCase()) {
            case "ID": return "Halo, Selamat Datang";
            case "JP": return "こんにちは, ようこそ";
            case "KR": return "안녕하세요, 환영합니다";
            default: return "Hello, Welcome";
        }
    }

    private void updateTextSmooth(String newText) {
        txtStatus.startAnimation(fadeIn);
        txtStatus.setText(newText);
    }

    private void showFallback() {
        if (!isLocationFound) {
            isLocationFound = true;
            showFrame3("ID", "Indonesia");
        }
    }

    private void navigateToMain() {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, 2500);
    }
}