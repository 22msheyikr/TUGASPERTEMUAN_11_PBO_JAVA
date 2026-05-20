public class Mahasiswa1 {
    private String nim;
    private String nama;
    private String alamat;
    private String matkul;
    private double nilaiAkhir;

    public Mahasiswa1(String nim, String nama,
        String alamat, String matkul,
        double nilaiAkhir) {
        this.nim = nim;
        this.nama = nama;
        this.alamat = alamat;
        this.matkul = matkul;
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getMatkul() {
        return matkul;
    }

    public double getNilaiAkhir() {
        return nilaiAkhir;
    }
}