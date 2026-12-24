package com.ff.aimbot;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class PermissionActivity extends AppCompatActivity {
    private static final int OVERLAY_REQUEST = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 80, 40, 40);
        root.setBackgroundColor(0xFF1A1A2E);

        TextView title = new TextView(this);
        title.setText("FF HEADSHOT AIMBOT");
        title.setTextColor(0xFF00FF88);
        title.setTextSize(24);
        title.setPadding(0, 0, 0, 40);
        root.addView(title);

        TextView step1 = new TextView(this);
        step1.setText("STEP 1: Overlay Permission");
        step1.setTextColor(0xFFFFFFFF);
        step1.setTextSize(16);
        root.addView(step1);

        Button overlayBtn = new Button(this);
        overlayBtn.setText("Grant Overlay Permission");
        overlayBtn.setBackgroundColor(0xFF00FF88);
        overlayBtn.setTextColor(0xFF000000);
        
        overlayBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    if (!Settings.canDrawOverlays(PermissionActivity.this)) {
                        Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                Uri.parse("package:" + getPackageName()));
                        startActivityForResult(intent, OVERLAY_REQUEST);
                    }
                }
            }
        });
        root.addView(overlayBtn);

        TextView step2 = new TextView(this);
        step2.setText("\nSTEP 2: Accessibility Service");
        step2.setTextColor(0xFFFFFFFF);
        step2.setTextSize(16);
        root.addView(step2);

        Button accBtn = new Button(this);
        accBtn.setText("Enable Accessibility");
        accBtn.setBackgroundColor(0xFF00FF88);
        accBtn.setTextColor(0xFF000000);
        accBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
            }
        });
        root.addView(accBtn);

        // Divisor (corrige el error de la línea 72)
        View divider = new View(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 2);
        params.setMargins(0, 40, 0, 40);
        divider.setLayoutParams(params);
        divider.setBackgroundColor(0xFF444444);
        root.addView(divider);

        setContentView(root);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == OVERLAY_REQUEST) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (Settings.canDrawOverlays(this)) {
                    Toast.makeText(this, "Overlay Permission Granted!", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
}
