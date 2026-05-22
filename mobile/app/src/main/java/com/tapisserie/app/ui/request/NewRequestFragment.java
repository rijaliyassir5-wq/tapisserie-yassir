package com.tapisserie.app.ui.request;

import android.Manifest;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;
import com.tapisserie.app.data.model.AiSuggestRequest;
import com.tapisserie.app.data.model.CreateRequestRequest;
import com.tapisserie.app.databinding.FragmentNewRequestBinding;
import com.tapisserie.app.util.FileUtil;
import com.tapisserie.app.util.Resource;

import java.io.File;

public class NewRequestFragment extends Fragment {

    private FragmentNewRequestBinding binding;
    private NewRequestViewModel viewModel;
    private FusedLocationProviderClient locationClient;

    private File imageFile;          // local file to upload
    private Uri cameraUri;           // FileProvider uri for the camera capture
    private Double latitude, longitude;

    private ActivityResultLauncher<Uri> takePicture;
    private ActivityResultLauncher<String> pickGallery;
    private ActivityResultLauncher<String> requestCamera;
    private ActivityResultLauncher<String> requestLocation;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Activity-result launchers MUST be registered before the fragment is STARTED.
        registerLaunchers();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentNewRequestBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(NewRequestViewModel.class);
        locationClient = LocationServices.getFusedLocationProviderClient(requireActivity());

        // Room type dropdown
        String[] rooms = {"salon", "chambre", "cuisine", "bureau"};
        ArrayAdapter<String> roomAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, rooms);
        binding.actRoomType.setAdapter(roomAdapter);
        binding.actRoomType.setText(rooms[0], false);

        binding.btnCamera.setOnClickListener(v -> ensureCameraThenCapture());
        binding.btnGallery.setOnClickListener(v -> pickGallery.launch("image/*"));
        binding.btnLocation.setOnClickListener(v -> ensureLocationThenFetch());
        binding.btnAi.setOnClickListener(v -> getAiSuggestion());
        binding.btnSubmit.setOnClickListener(v -> submit());
    }

    private void registerLaunchers() {
        takePicture = registerForActivityResult(new ActivityResultContracts.TakePicture(), success -> {
            if (Boolean.TRUE.equals(success) && imageFile != null) {
                showPreview(Uri.fromFile(imageFile));
            }
        });

        pickGallery = registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
            if (uri != null) {
                File f = FileUtil.fromUri(requireContext(), uri);
                if (f != null) {
                    imageFile = f;
                    showPreview(uri);
                }
            }
        });

        requestCamera = registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
            if (granted) launchCamera();
            else toast("Permission caméra refusée");
        });

        requestLocation = registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
            if (granted) fetchLocation();
            else toast("Permission de localisation refusée");
        });
    }

    private void showPreview(Uri uri) {
        if (binding == null) return;
        binding.imgPreview.setVisibility(View.VISIBLE);
        Glide.with(this).load(uri).centerCrop().into(binding.imgPreview);
    }

    // ---- Camera ----
    private void ensureCameraThenCapture() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            launchCamera();
        } else {
            requestCamera.launch(Manifest.permission.CAMERA);
        }
    }

    private void launchCamera() {
        imageFile = FileUtil.createImageFile(requireContext());
        cameraUri = FileProvider.getUriForFile(requireContext(),
                requireContext().getPackageName() + ".fileprovider", imageFile);
        takePicture.launch(cameraUri);
    }

    // ---- Location ----
    private void ensureLocationThenFetch() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            fetchLocation();
        } else {
            requestLocation.launch(Manifest.permission.ACCESS_FINE_LOCATION);
        }
    }

    @SuppressWarnings("MissingPermission")
    private void fetchLocation() {
        binding.tvLocation.setText("Localisation en cours…");
        locationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                .addOnSuccessListener(location -> {
                    if (location != null) {
                        latitude = location.getLatitude();
                        longitude = location.getLongitude();
                        binding.tvLocation.setText(String.format("📍 %.5f, %.5f", latitude, longitude));
                    } else {
                        binding.tvLocation.setText("Position introuvable, réessayez.");
                    }
                })
                .addOnFailureListener(e -> binding.tvLocation.setText("Erreur GPS: " + e.getMessage()));
    }

    // ---- AI suggestion ----
    private void getAiSuggestion() {
        String room = binding.actRoomType.getText().toString().trim();
        AiSuggestRequest req = new AiSuggestRequest(room, null,
                parse(binding.etWidth), parse(binding.etHeight), parse(binding.etLength));
        binding.tvAi.setText("Génération de la suggestion…");
        binding.cardAi.setVisibility(View.VISIBLE);
        viewModel.aiSuggest(req).observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.LOADING) return;
            if (res.status == Resource.Status.SUCCESS && res.data != null) {
                StringBuilder sb = new StringBuilder(res.data.suggestion);
                if (res.data.colors != null && !res.data.colors.isEmpty()) {
                    sb.append("\n\nCouleurs suggérées : ").append(TextUtils.join(", ", res.data.colors));
                }
                binding.tvAi.setText(sb.toString());
            } else {
                binding.tvAi.setText("Suggestion indisponible: " + res.message);
            }
        });
    }

    // ---- Submit ----
    private void submit() {
        String room = binding.actRoomType.getText().toString().trim();
        if (TextUtils.isEmpty(room)) {
            toast("Choisissez un type de pièce");
            return;
        }
        setLoading(true);
        if (imageFile != null) {
            viewModel.uploadImage(imageFile).observe(getViewLifecycleOwner(), res -> {
                if (res.status == Resource.Status.LOADING) return;
                if (res.status == Resource.Status.SUCCESS) {
                    createRequest(res.data);
                } else {
                    setLoading(false);
                    toast("Upload échoué: " + res.message);
                }
            });
        } else {
            createRequest(null);
        }
    }

    private void createRequest(String imageUrl) {
        CreateRequestRequest body = new CreateRequestRequest();
        body.roomType = binding.actRoomType.getText().toString().trim();
        body.width = parse(binding.etWidth);
        body.height = parse(binding.etHeight);
        body.length = parse(binding.etLength);
        body.image = imageUrl;
        body.latitude = latitude;
        body.longitude = longitude;

        viewModel.createRequest(body).observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.LOADING) return;
            setLoading(false);
            if (res.status == Resource.Status.SUCCESS) {
                toast("Demande envoyée ✓");
                resetForm();
            } else {
                toast("Erreur: " + res.message);
            }
        });
    }

    private void resetForm() {
        binding.etWidth.setText("");
        binding.etHeight.setText("");
        binding.etLength.setText("");
        binding.imgPreview.setVisibility(View.GONE);
        binding.cardAi.setVisibility(View.GONE);
        binding.tvLocation.setText("Position non partagée");
        imageFile = null;
        latitude = null;
        longitude = null;
    }

    private Double parse(com.google.android.material.textfield.TextInputEditText edit) {
        String s = edit.getText() == null ? "" : edit.getText().toString().trim();
        if (TextUtils.isEmpty(s)) return null;
        try { return Double.parseDouble(s); } catch (NumberFormatException e) { return null; }
    }

    private void setLoading(boolean loading) {
        binding.progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        binding.btnSubmit.setEnabled(!loading);
    }

    private void toast(String msg) {
        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
