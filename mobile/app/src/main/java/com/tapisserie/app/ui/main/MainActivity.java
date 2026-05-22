package com.tapisserie.app.ui.main;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.tapisserie.app.R;
import com.tapisserie.app.databinding.ActivityMainBinding;
import com.tapisserie.app.ui.chat.ChatFragment;
import com.tapisserie.app.ui.profile.ProfileFragment;
import com.tapisserie.app.ui.request.NewRequestFragment;
import com.tapisserie.app.ui.request.RequestsFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            switchTo(new RequestsFragment());
        }

        binding.bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_requests) {
                switchTo(new RequestsFragment());
            } else if (id == R.id.nav_new) {
                switchTo(new NewRequestFragment());
            } else if (id == R.id.nav_chat) {
                switchTo(new ChatFragment());
            } else if (id == R.id.nav_profile) {
                switchTo(new ProfileFragment());
            }
            return true;
        });
    }

    private void switchTo(@NonNull Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
