package id.faros.absensi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private ArrayList<HistoryModel> list;

    public HistoryAdapter(ArrayList<HistoryModel> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTanggal, txtWaktu, txtStatus, txtLokasi;
        ImageView imgFoto;

        public ViewHolder(View itemView) {
            super(itemView);
            txtTanggal = itemView.findViewById(R.id.txtTanggal);
            txtWaktu = itemView.findViewById(R.id.txtWaktu);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            txtLokasi = itemView.findViewById(R.id.txtLokasi);
            imgFoto = itemView.findViewById(R.id.imgFoto);
        }
    }

    @Override
    public HistoryAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        HistoryModel data = list.get(position);
        holder.txtTanggal.setText(data.getTanggal());
        holder.txtWaktu.setText(data.getWaktu());
        holder.txtStatus.setText(data.getStatus());
        holder.txtLokasi.setText(data.getLokasi());

        if (data.getFoto() != null) {
            Bitmap bmp = BitmapFactory.decodeByteArray(data.getFoto(), 0, data.getFoto().length);
            holder.imgFoto.setImageBitmap(bmp);
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
