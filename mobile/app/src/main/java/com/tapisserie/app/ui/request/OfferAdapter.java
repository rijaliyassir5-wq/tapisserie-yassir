package com.tapisserie.app.ui.request;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tapisserie.app.R;
import com.tapisserie.app.data.model.OfferModel;
import com.tapisserie.app.util.StatusUtil;

import java.util.ArrayList;
import java.util.List;

public class OfferAdapter extends RecyclerView.Adapter<OfferAdapter.VH> {

    public interface OnOfferAction {
        void onRespond(OfferModel offer, String status); // ACCEPTED | REJECTED
    }

    private final List<OfferModel> items = new ArrayList<>();
    private final OnOfferAction listener;

    public OfferAdapter(OnOfferAction listener) {
        this.listener = listener;
    }

    public void submit(List<OfferModel> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_offer, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        OfferModel o = items.get(position);
        h.tvPrice.setText(String.format("%s MAD", o.price == null ? "—" : o.price));
        h.tvDelay.setText(o.deliveryDelay == null || o.deliveryDelay.isEmpty()
                ? "Délai non précisé" : "Délai : " + o.deliveryDelay);
        h.tvDesc.setText(o.description == null ? "" : o.description);
        h.tvStatus.setText(StatusUtil.offerLabel(o.status));

        boolean pending = "SENT".equals(o.status);
        h.actions.setVisibility(pending ? View.VISIBLE : View.GONE);
        h.btnAccept.setOnClickListener(v -> listener.onRespond(o, "ACCEPTED"));
        h.btnReject.setOnClickListener(v -> listener.onRespond(o, "REJECTED"));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvPrice, tvDelay, tvDesc, tvStatus;
        LinearLayout actions;
        Button btnAccept, btnReject;

        VH(@NonNull View v) {
            super(v);
            tvPrice = v.findViewById(R.id.tvPrice);
            tvDelay = v.findViewById(R.id.tvDelay);
            tvDesc = v.findViewById(R.id.tvDesc);
            tvStatus = v.findViewById(R.id.tvOfferStatus);
            actions = v.findViewById(R.id.actions);
            btnAccept = v.findViewById(R.id.btnAccept);
            btnReject = v.findViewById(R.id.btnReject);
        }
    }
}
