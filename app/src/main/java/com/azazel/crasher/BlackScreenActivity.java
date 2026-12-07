package com.azazel.crasher;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class BlackScreenActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        }
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON |
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED |
                WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON |
                WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN);

        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.BLACK);

        TextView tv = new TextView(this);
        tv.setText("SISTEM TERKUNCI\n\nAktivitas mencurigakan terdeteksi.\n\nUntuk membuka HP ini, hubungi Admin via WhatsApp:");
        tv.setTextColor(Color.parseColor("#FF0000"));
        tv.setTextSize(18);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(32, 32, 32, 32);

        Button btn = new Button(this);
        btn.setText("CHAT ADMIN SEKARANG");
        btn.setBackgroundColor(Color.parseColor("#25D366"));
        btn.setTextColor(Color.WHITE);
        btn.setTextSize(16);
        btn.setOnClickListener(v -> {
            try {
                // GANTI NOMOR DI BAWAH INI PAKE NOMOR WA LU
                Intent wa = new Intent(Intent.ACTION_VIEW);
                wa.setData(Uri.parse("https://wa.me/6281929147244"));
                startActivity(wa);
            } catch (Exception e) {}
        });

        layout.addView(tv);
        layout.addView(btn);
        setContentView(layout);
    }

    @Override
    public void onBackPressed() {
        // Block back button
    }
}
