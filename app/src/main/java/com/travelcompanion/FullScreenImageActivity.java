package com.travelcompanion;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.io.File;

/**
 * FullScreenImageActivity.java - Full Screen Image Viewer
 * 
 * Displays journal photos in full screen mode.
 */
public class FullScreenImageActivity extends AppCompatActivity {
    
    public static final String EXTRA_IMAGE_PATH = "extra_image_path";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_screen_image);
        
        // Hide system UI for immersive experience
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
        
        ImageView imageView = findViewById(R.id.iv_full_screen);
        View btnClose = findViewById(R.id.btn_close);
        
        String imagePath = getIntent().getStringExtra(EXTRA_IMAGE_PATH);
        
        if (imagePath != null) {
            if (imagePath.startsWith("content://")) {
                Glide.with(this)
                        .load(Uri.parse(imagePath))
                        .into(imageView);
            } else {
                Glide.with(this)
                        .load(new File(imagePath))
                        .into(imageView);
            }
        }
        
        btnClose.setOnClickListener(v -> finish());
        imageView.setOnClickListener(v -> finish());
    }
}
