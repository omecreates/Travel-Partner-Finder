package com.example.travelpartnerfinder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.travelpartnerfinder.databinding.ActivityProfileSetupBinding;
import com.example.travelpartnerfinder.models.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;

public class ProfileSetupActivity extends AppCompatActivity {
    private ActivityProfileSetupBinding binding;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileSetupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        binding.buttonSave.setOnClickListener(v -> saveProfile());
    }

    private void saveProfile() {
        String name = binding.inputName.getEditText().getText().toString().trim();
        String ageStr = binding.inputAge.getEditText().getText().toString().trim();
        String bio = binding.inputBio.getEditText().getText().toString().trim();
        String travelStyle = binding.inputTravelStyle.getEditText().getText().toString().trim();

        if (name.isEmpty() || ageStr.isEmpty()) {
            Toast.makeText(this, "Name and Age are required", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);
        String userId = mAuth.getCurrentUser().getUid();

        User user = new User(userId, name, age, bio, travelStyle, "", new ArrayList<>());

        db.collection("users").document(userId)
            .set(user)
            .addOnSuccessListener(aVoid -> {
                Toast.makeText(ProfileSetupActivity.this, "Profile Saved!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(ProfileSetupActivity.this, MainActivity.class));
                finish();
            })
            .addOnFailureListener(e -> {
                Toast.makeText(ProfileSetupActivity.this, "Error saving profile", Toast.LENGTH_SHORT).show();
            });
    }
}
