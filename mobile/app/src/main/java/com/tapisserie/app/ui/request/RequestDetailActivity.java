package com.tapisserie.app.ui.request;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.tapisserie.app.R;
import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.databinding.ActivityRequestDetailBinding;
import com.tapisserie.app.util.Resource;
import com.tapisserie.app.util.StatusUtil;

public class RequestDetailActivity extends AppCompatActivity implements OnMapReadyCallback {

    public static final String EXTRA_ID = "request_id";

    private ActivityRequestDetailBinding binding;
    private RequestDetailViewModel viewModel;
    private OfferAdapter offerAdapter;
    private long requestId;
    private RequestModel request;
    private GoogleMap googleMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRequestDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        requestId = getIntent().getLongExtra(EXTRA_ID, -1);
        viewModel = new ViewModelProvider(this).get(RequestDetailViewModel.class);

        binding.toolbar.setNavigationOnClickListener(v -> finish());

        offerAdapter = new OfferAdapter(this::respondToOffer);
        binding.recyclerOffers.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerOffers.setNestedScrollingEnabled(false);
        binding.recyclerOffers.setAdapter(offerAdapter);

        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.mapFragment);
        if (mapFragment != null) mapFragment.getMapAsync(this);

        loadRequest();
        loadOffers();
    }

    private void loadRequest() {
        viewModel.getRequest(requestId).observe(this, res -> {
            if (res.status == Resource.Status.SUCCESS && res.data != null) {
                request = res.data;
                bind(res.data);
                updateMap();
            } else if (res.status == Resource.Status.ERROR) {
                Toast.makeText(this, res.message, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void loadOffers() {
        viewModel.getOffers(requestId).observe(this, res -> {
            if (res.status == Resource.Status.SUCCESS) {
                offerAdapter.submit(res.data);
                boolean empty = res.data == null || res.data.isEmpty();
                binding.tvNoOffers.setVisibility(empty ? View.VISIBLE : View.GONE);
            }
        });
    }

    private void bind(RequestModel r) {
        binding.tvRoom.setText(capitalize(r.roomType));
        binding.tvDims.setText(String.format("Dimensions : %s × %s × %s m (L×l×H)",
                fmt(r.length), fmt(r.width), fmt(r.height)));
        binding.tvStatus.setText(StatusUtil.requestLabel(r.status));
        binding.tvStatus.setBackgroundColor(StatusUtil.requestColor(r.status));
        if (r.image != null && !r.image.isEmpty()) {
            Glide.with(this).load(r.image).centerCrop()
                    .placeholder(R.drawable.ic_photo_placeholder).into(binding.imgRoom);
        } else {
            binding.imgRoom.setImageResource(R.drawable.ic_photo_placeholder);
        }
        boolean hasLocation = r.latitude != null && r.longitude != null;
        binding.mapCard.setVisibility(hasLocation ? View.VISIBLE : View.GONE);
    }

    private void respondToOffer(com.tapisserie.app.data.model.OfferModel offer, String status) {
        viewModel.updateOfferStatus(offer.id, status).observe(this, res -> {
            if (res.status == Resource.Status.SUCCESS) {
                Toast.makeText(this, "ACCEPTED".equals(status) ? "Offre acceptée ✓" : "Offre refusée",
                        Toast.LENGTH_SHORT).show();
                loadOffers();
            } else if (res.status == Resource.Status.ERROR) {
                Toast.makeText(this, res.message, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onMapReady(GoogleMap map) {
        this.googleMap = map;
        updateMap();
    }

    private void updateMap() {
        if (googleMap == null || request == null
                || request.latitude == null || request.longitude == null) {
            return;
        }
        LatLng pos = new LatLng(request.latitude, request.longitude);
        googleMap.clear();
        googleMap.addMarker(new MarkerOptions().position(pos).title("Position du client"));
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f));
    }

    private String fmt(Double d) {
        return d == null ? "?" : String.valueOf(d);
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return "";
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
