package com.example.golfstroke;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private AnimationDrawable golfAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imgGolf = findViewById(R.id.imgGolf);
        imgGolf.setBackgroundResource(R.drawable.golf_animation);
        golfAnimation = (AnimationDrawable) imgGolf.getBackground();

        Button btnFrame = findViewById(R.id.btnFrame);
        Button btnTween = findViewById(R.id.btnTween);

        btnFrame.setOnClickListener(v -> golfAnimation.start());

        btnTween.setOnClickListener(v -> {
            golfAnimation.stop();
            startActivity(new Intent(MainActivity.this, SwingActivity.class));
        });
    }
}