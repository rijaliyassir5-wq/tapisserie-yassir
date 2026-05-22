package com.tapisserie.app.ui.chat;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.tapisserie.app.data.SessionManager;
import com.tapisserie.app.databinding.FragmentChatBinding;
import com.tapisserie.app.util.Resource;

public class ChatFragment extends Fragment {

    private static final long POLL_INTERVAL_MS = 4000;

    private FragmentChatBinding binding;
    private ChatViewModel viewModel;
    private MessageAdapter adapter;
    private long myId;
    private long supportId = -1;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable poller = new Runnable() {
        @Override public void run() {
            if (supportId > 0) loadMessages();
            handler.postDelayed(this, POLL_INTERVAL_MS);
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentChatBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(ChatViewModel.class);
        myId = new SessionManager(requireContext()).getUserId();

        adapter = new MessageAdapter(myId);
        LinearLayoutManager lm = new LinearLayoutManager(requireContext());
        lm.setStackFromEnd(true);
        binding.recycler.setLayoutManager(lm);
        binding.recycler.setAdapter(adapter);

        binding.btnSend.setOnClickListener(v -> send());

        // Resolve the support contact, then start polling the conversation.
        viewModel.getSupport().observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.SUCCESS && res.data != null) {
                supportId = res.data.id;
                binding.tvHeader.setText("Support — " + res.data.fullname);
                loadMessages();
            } else if (res.status == Resource.Status.ERROR) {
                binding.tvHeader.setText("Support indisponible");
            }
        });
    }

    private void loadMessages() {
        if (supportId <= 0) return;
        viewModel.getConversation(supportId).observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.SUCCESS && res.data != null) {
                adapter.submit(res.data);
                if (res.data.size() > 0) {
                    binding.recycler.scrollToPosition(res.data.size() - 1);
                }
            }
        });
    }

    private void send() {
        String text = binding.etMessage.getText().toString().trim();
        if (TextUtils.isEmpty(text) || supportId <= 0) return;
        binding.etMessage.setText("");
        viewModel.sendMessage(supportId, text, null).observe(getViewLifecycleOwner(), res -> {
            if (res.status == Resource.Status.SUCCESS) {
                loadMessages();
            } else if (res.status == Resource.Status.ERROR) {
                Toast.makeText(requireContext(), res.message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        handler.postDelayed(poller, POLL_INTERVAL_MS);
    }

    @Override
    public void onPause() {
        super.onPause();
        handler.removeCallbacks(poller);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacks(poller);
        binding = null;
    }
}
