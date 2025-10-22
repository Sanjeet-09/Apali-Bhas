package com.example.aaplibhas;

import static com.example.aaplibhas.utility.NetworkUtils.isConnected;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aaplibhas.fragments.NoInternetFragment;

public class SpalshActivtiy extends AppCompatActivity {

    private static final int SPLASH_DURATION = 5000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_spalsh_activtiy);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (isConnected(SpalshActivtiy.this)) {
                    Intent intent = new Intent(SpalshActivtiy.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.main, new NoInternetFragment())
                            .commit();
                }
            }
        }, SPLASH_DURATION);
    }
}