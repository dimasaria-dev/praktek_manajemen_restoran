import java.util.ArrayList;
import java.io.*;

class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilSemuaMenu() {
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong!");
            return;
        }

        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu();
        }
    }

    public MenuItem getItem(int index) throws Exception {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new Exception("Menu tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    public int jumlahMenu() {
        return daftarMenu.size();
    }

    // Simpan menu ke file
    public void simpanMenu() {
        try {
            PrintWriter writer = new PrintWriter("menu.txt");

            for (MenuItem item : daftarMenu) {
                writer.println(
                    item.getKategori() + "," +
                    item.getNama() + "," +
                    item.getHarga()
                );
            }

            writer.close();
            System.out.println("Menu berhasil disimpan.");
        } catch (Exception e) {
            System.out.println("Gagal menyimpan menu.");
        }
    }

    // Load menu dari file
    public void loadMenu() {
        try {
            File file = new File("menu.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader reader = new BufferedReader(
                new FileReader(file)
            );

            String data;

            while ((data = reader.readLine()) != null) {
                String[] pecah = data.split(",");

                String kategori = pecah[0];
                String nama = pecah[1];
                double harga = Double.parseDouble(pecah[2]);

                if (kategori.equals("Makanan")) {
                    tambahMenu(new Makanan(nama, harga, "Umum"));
                } else if (kategori.equals("Minuman")) {
                    tambahMenu(new Minuman(nama, harga, "Umum"));
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Gagal load menu.");
        }
    }
}