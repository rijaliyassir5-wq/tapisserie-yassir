package com.tapisserie.app.ui.chat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.tapisserie.app.R;
import com.tapisserie.app.data.model.MessageModel;

import java.util.ArrayList;
import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.VH> {

    private static final int TYPE_MINE = 1;
    private static final int TYPE_OTHER = 2;

    private final List<MessageModel> items = new ArrayList<>();
    private final long myId;

    public MessageAdapter(long myId) {
        this.myId = myId;
    }

    public void submit(List<MessageModel> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position).senderId == myId ? TYPE_MINE : TYPE_OTHER;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layout = viewType == TYPE_MINE ? R.layout.item_message_mine : R.layout.item_message_other;
        View v = LayoutInflater.from(parent.getContext()).inflate(layout, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MessageModel m = items.get(position);
        if (m.content != null && !m.content.isEmpty()) {
            h.tvContent.setVisibility(View.VISIBLE);
            h.tvContent.setText(m.content);
        } else {
            h.tvContent.setVisibility(View.GONE);
        }
        if (m.image != null && !m.image.isEmpty()) {
            h.imgAttachment.setVisibility(View.VISIBLE);
            Glide.with(h.itemView.getContext()).load(m.image).into(h.imgAttachment);
        } else {
            h.imgAttachment.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvContent;
        ImageView imgAttachment;

        VH(@NonNull View v) {
            super(v);
            tvContent = v.findViewById(R.id.tvContent);
            imgAttachment = v.findViewById(R.id.imgAttachment);
        }
    }
}
