package id.faros.absensi;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import id.faros.absensi.databinding.ItemDashboardBinding;


public class DashboardAdapter extends RecyclerView.Adapter<DashboardAdapter.ViewHolder> {

    private final List<DashboardItem> items;

    public DashboardAdapter(List<DashboardItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDashboardBinding binding = ItemDashboardBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemDashboardBinding binding;

        public ViewHolder(ItemDashboardBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(DashboardItem item) {
            Context context = binding.getRoot().getContext();

            binding.itemTitle.setText(item.getTitle());
            binding.itemIcon.setImageResource(item.getIconRes());
            ((com.google.android.material.card.MaterialCardView) binding.getRoot())
                    .setCardBackgroundColor(ContextCompat.getColor(context, item.getColorRes()));

            binding.getRoot().setOnClickListener(v -> {
                Intent intent = new Intent(context, item.getDestinationActivity());
                context.startActivity(intent);
            });
        }
    }
}
