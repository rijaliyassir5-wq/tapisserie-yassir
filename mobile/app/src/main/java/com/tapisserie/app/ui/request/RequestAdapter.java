package com.tapisserie.app.ui.request;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.tapisserie.app.R;
import com.tapisserie.app.data.model.RequestModel;
import com.tapisserie.app.util.ImageUrlUtil;
import com.tapisserie.app.util.StatusUtil;

import java.util.ArrayList;
import java.util.List;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.VH> {

    public interface OnRequestClick {
        void onClick(RequestModel request);
    }

    private final List<RequestModel> items = new ArrayList<>();
    private final OnRequestClick listener;

    public RequestAdapter(OnRequestClick listener) {
        this.listener = listener;
    }

    public void submit(List<RequestModel> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_request, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        RequestModel r = items.get(position);
        h.tvRoom.setText(capitalize(r.roomType));
        h.tvDims.setText(formatDims(r));
        h.tvStatus.setText(StatusUtil.requestLabel(r.status));
        h.tvStatus.setBackgroundColor(StatusUtil.requestColor(r.status));
        Glide.with(h.itemView.getContext())
                .load(ImageUrlUtil.abs(r.image))
                .placeholder(R.drawable.ic_photo_placeholder)
                .error(R.drawable.ic_photo_placeholder)
                .centerCrop()
                .into(h.img);
        h.itemView.setOnClickListener(v -> listener.onClick(r));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    private String formatDims(RequestModel r) {
        return String.format("%s × %s × %s m",
                fmt(r.length), fmt(r.width), fmt(r.height));
    }

    private String fmt(Double d) {
        return d == null ? "?" : String.valueOf(d);
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return "";
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvRoom, tvDims, tvStatus;

        VH(@NonNull View v) {
            super(v);
            img = v.findViewById(R.id.imgRoom);
            tvRoom = v.findViewById(R.id.tvRoom);
            tvDims = v.findViewById(R.id.tvDims);
            tvStatus = v.findViewById(R.id.tvStatus);
        }
    }
}
