package id.faros.absensi;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.PercentFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;
import java.util.ArrayList;

public class LaporanActivity extends AppCompatActivity {

    TextView txtTotalGaji, txtTotalPengeluaran;
    PieChart pieChart;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laporan);

        txtTotalGaji = findViewById(R.id.txtTotalGaji);
        txtTotalPengeluaran = findViewById(R.id.txtTotalPengeluaran);
        pieChart = findViewById(R.id.pieChart);
        db = new DatabaseHelper(this);

        int totalGaji = getTotalGaji();
        int totalPengeluaran = getTotalPengeluaran();

        txtTotalGaji.setText("Total Gaji: Rp" + totalGaji);
        txtTotalPengeluaran.setText("Total Pengeluaran: Rp" + totalPengeluaran);

        showPieChart(totalGaji, totalPengeluaran);
    }

    private int getTotalGaji() {
        return db.getTotalGaji();
    }

    private int getTotalPengeluaran() {
        return db.getTotalPengeluaran();
    }

    private void showPieChart(int gaji, int pengeluaran) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        if (gaji > 0) entries.add(new PieEntry(gaji, "Gaji"));
        if (pengeluaran > 0) entries.add(new PieEntry(pengeluaran, "Pengeluaran"));

        PieDataSet dataSet = new PieDataSet(entries, "Distribusi Keuangan");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        dataSet.setValueTextColor(android.graphics.Color.WHITE);
        dataSet.setValueTextSize(14f);
        dataSet.setSliceSpace(3f);
        dataSet.setValueFormatter(new PercentFormatter(pieChart));

        PieData data = new PieData(dataSet);

        pieChart.setData(data);
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleRadius(40f);
        pieChart.setTransparentCircleRadius(45f);
        pieChart.setCenterText("Gaji vs Pengeluaran");
        pieChart.setCenterTextSize(18f);
        pieChart.setEntryLabelColor(android.graphics.Color.BLACK);
        pieChart.setEntryLabelTextSize(12f);
        pieChart.animateY(1400, com.github.mikephil.charting.animation.Easing.EaseInOutQuad);

        Legend legend = pieChart.getLegend();
        legend.setEnabled(true);
        legend.setTextSize(14f);
        legend.setFormSize(14f);
        legend.setXEntrySpace(10f);
        legend.setYEntrySpace(5f);
        legend.setForm(Legend.LegendForm.CIRCLE);

        pieChart.invalidate(); // Refresh
    }
}
