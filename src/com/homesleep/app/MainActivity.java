package com.homesleep.app;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.BLACK);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);

        TextView title = new TextView(this);
        title.setText("HomeSleep (Root)");
        title.setTextColor(Color.WHITE);
        title.setTextSize(20);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView desc = new TextView(this);
        desc.setText("1. Tekan Tes Sleep untuk memberi izin root.\n2. Buka Pengaturan Home lalu pilih HomeSleep.");
        desc.setTextColor(Color.LTGRAY);
        desc.setTextSize(14);
        desc.setGravity(Gravity.CENTER);
        desc.setPadding(0, pad / 2, 0, pad);
        layout.addView(desc);

        Button btnTest = new Button(this);
        btnTest.setText("Tes Sleep (Izin Root)");
        btnTest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, SleepActivity.class));
            }
        });
        layout.addView(btnTest);

        Button btnSettings = new Button(this);
        btnSettings.setText("Buka Pengaturan Home");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = pad / 2;
        btnSettings.setLayoutParams(lp);
        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(new Intent(Settings.ACTION_VOICE_INPUT_SETTINGS));
                } catch (Exception e) {
                    try {
                        startActivity(new Intent(Settings.ACTION_SETTINGS));
                    } catch (Exception ignored) {
                    }
                    Toast.makeText(MainActivity.this,
                            "Buka Aplikasi > Aplikasi default > Aplikasi bantuan perangkat",
                            Toast.LENGTH_LONG).show();
                }
            }
        });
        layout.addView(btnSettings);

        setContentView(layout);
    }
}
