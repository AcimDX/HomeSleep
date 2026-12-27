package com.homesleep.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

public class SleepActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        new Thread(new Runnable() {
            @Override
            public void run() {
                int code = -1;
                try {
                    Process p = Runtime.getRuntime().exec(
                            new String[]{"su", "-c", "input keyevent 223"});
                    code = p.waitFor();
                } catch (Exception ignored) {
                }
                final int exitCode = code;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (exitCode != 0) {
                            Toast.makeText(getApplicationContext(),
                                    "Gagal sleep (kode: " + exitCode + "). Cek izin root.",
                                    Toast.LENGTH_SHORT).show();
                        }
                        finish();
                        overridePendingTransition(0, 0);
                    }
                });
            }
        }).start();
    }
}
