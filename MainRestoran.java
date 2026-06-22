import java.util.Scanner;
import java.util.InputMismatchException;

public class MainRestoran {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        menu.loadMenu();

        int pilih = 0;

        do {

            try {

                System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
                System.out.println("1. Tambah Menu");
                System.out.println("2. Tampilkan Menu");
                System.out.println("3. Pesan Menu");
                System.out.println("4. Tampilkan Struk");
                System.out.println("5. Simpan Menu");
                System.out.println("6. Keluar");

                System.out.print("Pilih menu : ");

                pilih = input.nextInt();
                input.nextLine();

                switch (pilih) {

                    case 1:

                        System.out.println("\n1. Makanan");
                        System.out.println("2. Minuman");
                        System.out.println("3. Diskon");

                        System.out.print("Pilih jenis : ");

                        int jenis = input.nextInt();
                        input.nextLine();

                        System.out.print("Nama : ");
                        String nama = input.nextLine();

                        // VALIDASI NAMA
                        if (nama.trim().isEmpty()) {

                            System.out.println(
                                "Nama tidak boleh kosong!"
                            );

                            break;
                        }

                        if (jenis == 1) {

                            System.out.print("Harga : ");

                            double harga =
                                input.nextDouble();

                            input.nextLine();

                            // VALIDASI HARGA
                            if (harga <= 0) {

                                System.out.println(
                                    "Harga harus lebih dari 0!"
                                );

                                break;
                            }

                            System.out.print(
                                "Jenis makanan : "
                            );

                            String jm =
                                input.nextLine();

                            menu.tambahMenu(
                                new Makanan(
                                    nama,
                                    harga,
                                    jm
                                )
                            );

                            System.out.println(
                                "Makanan berhasil ditambahkan."
                            );

                        } else if (jenis == 2) {

                            System.out.print("Harga : ");

                            double harga =
                                input.nextDouble();

                            input.nextLine();

                            if (harga <= 0) {

                                System.out.println(
                                    "Harga harus lebih dari 0!"
                                );

                                break;
                            }

                            System.out.print(
                                "Jenis minuman : "
                            );

                            String jmin =
                                input.nextLine();

                            menu.tambahMenu(
                                new Minuman(
                                    nama,
                                    harga,
                                    jmin
                                )
                            );

                            System.out.println(
                                "Minuman berhasil ditambahkan."
                            );

                        } else if (jenis == 3) {

                            System.out.print(
                                "Diskon (%) : "
                            );

                            double d =
                                input.nextDouble();

                            // VALIDASI DISKON
                            if (d < 0 || d > 100) {

                                System.out.println(
                                    "Diskon harus 0-100%"
                                );

                                break;
                            }

                            menu.tambahMenu(
                                new Diskon(nama, d)
                            );

                            System.out.println(
                                "Diskon berhasil ditambahkan."
                            );

                        } else {

                            System.out.println(
                                "Jenis menu tidak valid!"
                            );
                        }

                        break;

                    case 2:

                        menu.tampilSemuaMenu();

                        break;

                    case 3:

                        try {

                            menu.tampilSemuaMenu();

                            if (menu.jumlahMenu() == 0) {

                                System.out.println(
                                    "Menu kosong."
                                );

                                break;
                            }

                            System.out.print(
                                "Pilih nomor menu : "
                            );

                            int nomor =
                                input.nextInt();

                            MenuItem item =
                                menu.getItem(nomor - 1);

                            pesanan.tambahPesanan(item);

                            System.out.println(
                                "Pesanan berhasil ditambahkan."
                            );

                        } catch (Exception e) {

                            System.out.println(
                                "Error : " +
                                e.getMessage()
                            );
                        }

                        break;

                    case 4:

                        pesanan.tampilStruk();
                        pesanan.simpanStruk();

                        break;

                    case 5:

                        menu.simpanMenu();

                        break;

                    case 6:

                        System.out.println(
                            "Terima kasih."
                        );

                        break;

                    default:

                        System.out.println(
                            "Pilihan tidak tersedia."
                        );
                }

            } catch (InputMismatchException e) {

                System.out.println(
                    "Input harus berupa angka!"
                );

                input.nextLine();

            } catch (Exception e) {

                System.out.println(
                    "Terjadi kesalahan : " +
                    e.getMessage()
                );
            }

        } while (pilih != 6);

        input.close();
    }
}