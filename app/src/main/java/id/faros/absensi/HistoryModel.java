package id.faros.absensi;

public class HistoryModel {
    private String tanggal, waktu, status, lokasi;
    private byte[] foto;

    public HistoryModel(String tanggal, String waktu, String status, String lokasi, byte[] foto) {
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.status = status;
        this.lokasi = lokasi;
        this.foto = foto;
    }

    public String getTanggal() { return tanggal; }
    public String getWaktu() { return waktu; }
    public String getStatus() { return status; }
    public String getLokasi() { return lokasi; }
    public byte[] getFoto() { return foto; }
}
