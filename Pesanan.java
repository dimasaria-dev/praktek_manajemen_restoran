import java.util.ArrayList;
import java.io.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

class Pesanan {

    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
    }

    // Format Rupiah
   public String formatRupiah(double angka) {

    Locale indonesia = Locale.of("id", "ID");

    NumberFormat rupiah =
            NumberFormat.getCurrencyInstance(indonesia);

    return rupiah.format(angka);
}

    // Hitung Total
    public double hitungTotal() {

        double total = 0;
        double diskon = 0;

        for (MenuItem item : daftarPesanan) {

            if (item instanceof Diskon) {

                diskon =
                    ((Diskon) item).getDiskon();

            } else {

                total += item.getHarga();
            }
        }

        total = total - (total * diskon / 100);

        return total;
    }

    // Tampilkan Struk
    public void tampilStruk() {

        System.out.println("\n=================================");
        System.out.println("         STRUK PESANAN");
        System.out.println("=================================");

        // Tanggal dan Jam
        SimpleDateFormat sdf =
            new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        Date tanggal = new Date();

        System.out.println(
            "Tanggal : " + sdf.format(tanggal)
        );

        System.out.println("---------------------------------");

        for (MenuItem item : daftarPesanan) {

            if (!(item instanceof Diskon)) {

                System.out.println(
                    item.getNama() +
                    " - " +
                    formatRupiah(item.getHarga())
                );

            } else {

                System.out.println(
                    "Diskon : " +
                    ((Diskon) item).getDiskon() +
                    "%"
                );
            }
        }

        System.out.println("---------------------------------");

        System.out.println(
            "TOTAL : " +
            formatRupiah(hitungTotal())
        );

        System.out.println("=================================");
    }

    // Simpan Struk ke File
    public void simpanStruk() {

        try {

            PrintWriter writer =
                new PrintWriter("struk.txt");

            SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

            Date tanggal = new Date();

            writer.println("=================================");
            writer.println("         STRUK PESANAN");
            writer.println("=================================");

            writer.println(
                "Tanggal : " + sdf.format(tanggal)
            );

            writer.println("---------------------------------");

            for (MenuItem item : daftarPesanan) {

                if (!(item instanceof Diskon)) {

                    writer.println(
                        item.getNama() +
                        " - " +
                        formatRupiah(item.getHarga())
                    );

                } else {

                    writer.println(
                        "Diskon : " +
                        ((Diskon) item).getDiskon() +
                        "%"
                    );
                }
            }

            writer.println("---------------------------------");

            writer.println(
                "TOTAL : " +
                formatRupiah(hitungTotal())
            );

            writer.println("=================================");

            writer.close();

            System.out.println(
                "Struk berhasil disimpan."
            );

        } catch (Exception e) {

            System.out.println(
                "Gagal menyimpan struk."
            );
        }
    }
}