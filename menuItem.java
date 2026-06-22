import java.text.NumberFormat;
import java.util.Locale;

abstract class MenuItem {

    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {

        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Format Rupiah
    protected String formatRupiah(double angka) {

        Locale indonesia = Locale.of("id", "ID");

        NumberFormat rupiah =
            NumberFormat.getCurrencyInstance(indonesia);

        return rupiah.format(angka);
    }

    // Abstract Method
    public abstract void tampilMenu();
}