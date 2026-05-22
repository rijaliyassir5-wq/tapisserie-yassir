package com.tapisserie.app.ui.request;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.tapisserie.app.databinding.FragmentRequestsBinding;
import com.tapisserie.app.util.Resource;

public class RequestsFragment extends Fragment {

    private FragmentRequestsBinding binding;
    private RequestsViewModel viewModel;
    private RequestAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentRequestsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(RequestsViewModel.class);

        adapter = new RequestAdapter(request -> {
            Intent intent = new Intent(requireContext(), RequestDetailActivity.class);
            intent.putExtra(RequestDetailActivity.EXTRA_ID, request.id);
            startActivity(intent);
        });
        binding.recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recycler.setAdapter(adapter);

        binding.swipe.setOnRefreshListener(this::load);
        load();
    }

    private void load() {
        binding.swipe.setRefreshing(true);
        viewModel.getRequests().observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.LOADING) return;
            binding.swipe.setRefreshing(false);
            if (res.status == Resource.Status.SUCCESS) {
                adapter.submit(res.data);
                boolean empty = res.data == null || res.data.isEmpty();
                binding.tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            } else {
                binding.tvEmpty.setVisibility(View.VISIBLE);
                binding.tvEmpty.setText(res.message);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        if (viewModel != null) load();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
