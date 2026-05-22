package com.tapisserie.app.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.tapisserie.app.data.SessionManager;
import com.tapisserie.app.databinding.FragmentProfileBinding;
import com.tapisserie.app.ui.auth.LoginActivity;
import com.tapisserie.app.util.Resource;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private ProfileViewModel viewModel;
    private SessionManager session;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(ProfileViewModel.class);
        session = new SessionManager(requireContext());

        binding.tvEmail.setText(session.getEmail());
        binding.etFullname.setText(session.getFullname());
        binding.etPhone.setText(session.getPhone());
        binding.etAddress.setText(session.getAddress());

        binding.btnSave.setOnClickListener(v -> save());
        binding.btnLogout.setOnClickListener(v -> logout());
    }

    private void save() {
        String fullname = binding.etFullname.getText().toString().trim();
        if (TextUtils.isEmpty(fullname)) {
            Toast.makeText(requireContext(), "Le nom est requis", Toast.LENGTH_SHORT).show();
            return;
        }
        String phone = binding.etPhone.getText().toString().trim();
        String address = binding.etAddress.getText().toString().trim();

        binding.btnSave.setEnabled(false);
        viewModel.updateProfile(fullname, phone, address).observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.LOADING) return;
            binding.btnSave.setEnabled(true);
            if (res.status == Resource.Status.SUCCESS) {
                Toast.makeText(requireContext(), "Profil mis à jour ✓", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(requireContext(), res.message, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void logout() {
        session.clear();
        Intent intent = new Intent(requireContext(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        requireActivity().finish();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
