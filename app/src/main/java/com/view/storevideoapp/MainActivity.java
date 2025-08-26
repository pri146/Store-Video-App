package com.view.storevideoapp;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class MainActivity extends AppCompatActivity {

    private static final int PICK_VIDEO = 101;

    Button btnPick, btnUpload;
    Uri videoUri;

    StorageReference storageRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPick = findViewById(R.id.btn_pick_video);
        btnUpload = findViewById(R.id.btn_upload_video);

        storageRef = FirebaseStorage.getInstance().getReference();

        // Pick video from gallery
        btnPick.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("video/*");
            startActivityForResult(intent, PICK_VIDEO);
        });

        // Upload video
        btnUpload.setOnClickListener(v -> {
            if(videoUri != null){
                StorageReference videoRef = storageRef.child("videos/" + videoUri.getLastPathSegment());
                videoRef.putFile(videoUri)
                        .addOnSuccessListener(taskSnapshot -> Toast.makeText(MainActivity.this, "Video uploaded!", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e -> Toast.makeText(MainActivity.this, "Upload failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
            } else {
                Toast.makeText(MainActivity.this, "Select a video first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == PICK_VIDEO && resultCode == RESULT_OK && data != null){
            videoUri = data.getData();
            Toast.makeText(this, "Video selected!", Toast.LENGTH_SHORT).show();
            btnUpload.setEnabled(true);
        }
    }
}
