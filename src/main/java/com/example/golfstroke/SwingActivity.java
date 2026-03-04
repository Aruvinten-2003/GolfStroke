package com.example.golfstroke;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class SwingActivity extends AppCompatActivity {

    private ImageView imgSwing;
    private int rotationCount = 0;
    private final int MAX_ROTATIONS = 9;
    private final Handler handler = new Handler();
    private Runnable rotateRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_swing);

        imgSwing = findViewById(R.id.imgSwing);
        Button btnRotate = findViewById(R.id.btnRotate);
        Button btnBack = findViewById(R.id.btnBack);

        btnRotate.setOnClickListener(v -> {
            rotationCount = 0;
            imgSwing.setImageResource(R.drawable.golf5); // Ensure it's golf5
            startRotation();
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void startRotation() {
        rotateRunnable = new Runnable() {
            @Override
            public void run() {
                if (rotationCount < MAX_ROTATIONS) {
                    RotateAnimation rotate = new RotateAnimation(
                            0, 270,
                            RotateAnimation.RELATIVE_TO_SELF, 0.5f,
                            RotateAnimation.RELATIVE_TO_SELF, 0.5f);
                    rotate.setDuration(1000); // 1 second per rotation
                    rotate.setFillAfter(true);
                    imgSwing.startAnimation(rotate);
                    rotationCount++;
                    handler.postDelayed(this, 3000); // 3-second interval
                }
            }
        };
        handler.post(rotateRunnable);
    }
}
