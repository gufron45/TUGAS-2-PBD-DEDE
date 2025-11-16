package restoran;
import java.util.ArrayList;
import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori;

    Menu(String inputnama, double inputharga, String inputkategori) {
        nama = inputnama;
        harga = inputharga;
        kategori = inputkategori;
    }

    @Override
    public String toString() {
        return nama + " - Rp." + (int) harga;
    }
}

public class main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Menu> daftarMenu = new ArrayList<>();
        // Inisialisasi menu awal
        daftarMenu.add(new Menu("Nasi Goreng Spesial", 30000, "makanan"));
        daftarMenu.add(new Menu("Mie Goreng Singapura", 35000, "makanan"));
        daftarMenu.add(new Menu("Soto Ayam Wagyu", 50000, "makanan"));
        daftarMenu.add(new Menu("Es Jeruk Belanda", 15000, "minuman"));
        daftarMenu.add(new Menu("Es Teh Manis", 24000, "minuman"));

        while (true) {
            System.out.println("\n===== APLIKASI RESTORAN =====");
            System.out.println("1. Pelanggan (Pesan)");
            System.out.println("2. Pengelolaan Menu (Pemilik)");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilihanUtama = readIntInRange(1, 3);

            if (pilihanUtama == 1) {
                modePelanggan(daftarMenu);
            } else if (pilihanUtama == 2) {
                modePengelolaan(daftarMenu);
            } else {
                System.out.println("Terima kasih. Program selesai.");
                break;
            }
        }
    }

    // ---------- MODE PELANGGAN ----------
    static void modePelanggan(ArrayList<Menu> daftarMenu) {
        ArrayList<Menu> pesanan = new ArrayList<>();
        System.out.println("\n--- MODE PELANGGAN: Pemesanan ---");

        while (true) {
            System.out.println("\nDaftar Menu:");
            printMenuWithNumbers(daftarMenu);
            System.out.println("0. Selesai / Checkout");
            System.out.print("Masukkan nomor menu untuk dipesan (atau 0 untuk selesai): ");
            int pilihan = readIntNonNegative();

            if (pilihan == 0) {
                if (pesanan.isEmpty()) {
                    System.out.println("Anda belum memesan apa-apa.");
                }
                checkout(pesanan, daftarMenu);
                break;
            } else if (pilihan >= 1 && pilihan <= daftarMenu.size()) {
                Menu dipilih = daftarMenu.get(pilihan - 1);
                pesanan.add(dipilih);
                System.out.println("Ditambahkan: " + dipilih);
                System.out.println("Pesanan saat ini: " + pesanan.size() + " item");
            } else {
                System.out.println("Nomor tidak valid. Silakan coba lagi.");
            }
        }
    }

    static void checkout(ArrayList<Menu> pesanan, ArrayList<Menu> daftarMenu) {
        if (pesanan.isEmpty()) {
            return;
        }
        System.out.println("\n--- Checkout ---");
        System.out.println("Pesanan Anda:");
        for (int i = 0; i < pesanan.size(); i++) {
            System.out.println((i + 1) + ". " + pesanan.get(i));
        }

        double subtotal = 0;
        for (Menu m : pesanan) subtotal += m.harga;

        // Promo buy 1 get 1 untuk pembelian > 50.000
        if (subtotal > 50000) {
            System.out.println("\nSelamat! Anda berhak membeli 1 minuman (Buy 1 Get 1).");
            System.out.print("Apakah Anda ingin menambahkan minuman B1G1 sekarang? (ya/tidak): ");
            String yaNo = readYesNo();
            if (yaNo.equalsIgnoreCase("ya")) {
                // tampilkan hanya minuman
                ArrayList<Menu> daftarMinuman = new ArrayList<>();
                for (Menu m : daftarMenu) if (m.kategori.equalsIgnoreCase("minuman")) daftarMinuman.add(m);

                if (daftarMinuman.isEmpty()) {
                    System.out.println("Tidak ada minuman tersedia.");
                } else {
                    System.out.println("Pilih minuman untuk B1G1:");
                    for (int i = 0; i < daftarMinuman.size(); i++) {
                        System.out.println((i + 1) + ". " + daftarMinuman.get(i));
                    }
                    System.out.print("Nomor minuman: ");
                    int nom = readIntInRange(1, daftarMinuman.size());
                    Menu pilihMinum = daftarMinuman.get(nom - 1);
                    pesanan.add(pilihMinum); // pembelian
                    // tambahkan item gratis (harga 0)
                    pesanan.add(new Menu(pilihMinum.nama + " (Gratis)", 0, "minuman"));
                    System.out.println("Ditambahkan: " + pilihMinum.nama + " + gratis 1 buah");
                    // recompute subtotal (gratis tidak menambah)
                    subtotal = 0;
                    for (Menu m : pesanan) subtotal += m.harga;
                }
            }
        }

        // Diskon 10% untuk subtotal > 100.000
        double diskon = (subtotal > 100000) ? subtotal * 0.1 : 0;
        double pajak = subtotal * 0.1; // 10%
        double biayaLayanan = 20000;
        double total = subtotal - diskon + pajak + biayaLayanan;

        System.out.println("\nRincian:");
        System.out.println("Subtotal: Rp. " + (int) subtotal);
        System.out.println("Diskon: Rp. " + (int) diskon);
        System.out.println("Pajak (10%): Rp. " + (int) pajak);
        System.out.println("Biaya layanan: Rp. " + (int) biayaLayanan);
        System.out.println("Total akhir: Rp. " + (int) total);
        System.out.println("Terima kasih telah memesan!");
    }

    // ---------- MODE PENGELOLAAN ----------
    static void modePengelolaan(ArrayList<Menu> daftarMenu) {
        while (true) {
            System.out.println("\n--- PENGELOLAAN MENU (Pemilik) ---");
            System.out.println("1. Tampilkan daftar menu");
            System.out.println("2. Tambah menu baru");
            System.out.println("3. Ubah (edit) menu");
            System.out.println("4. Hapus menu");
            System.out.println("5. Kembali ke menu utama");
            System.out.print("Pilih: ");
            int pil = readIntInRange(1, 5);

            if (pil == 1) {
                System.out.println("\nDaftar Menu:");
                printMenuWithNumbers(daftarMenu);
            } else if (pil == 2) {
                tambahMenu(daftarMenu);
            } else if (pil == 3) {
                ubahMenu(daftarMenu);
            } else if (pil == 4) {
                hapusMenu(daftarMenu);
            } else {
                break; // kembali
            }
        }
    }

    static void tambahMenu(ArrayList<Menu> daftarMenu) {
        System.out.println("\n--- Tambah Menu Baru ---");
        System.out.print("Nama menu: ");
        String nama = input.nextLine().trim();
        System.out.print("Harga (angka): ");
        double harga = readDoublePositive();
        System.out.print("Kategori (makanan/minuman): ");
        String kategori = readKategori();
        daftarMenu.add(new Menu(nama, harga, kategori));
        System.out.println("Menu berhasil ditambahkan.");
    }

    static void ubahMenu(ArrayList<Menu> daftarMenu) {
        if (daftarMenu.isEmpty()) {
            System.out.println("Daftar menu kosong.");
            return;
        }
        System.out.println("\n--- Ubah Menu ---");
        printMenuWithNumbers(daftarMenu);
        System.out.print("Pilih nomor menu yang ingin diubah: ");
        int nomor = readIntInRange(1, daftarMenu.size());
        Menu target = daftarMenu.get(nomor - 1);

        System.out.println("Anda memilih: " + target);
        System.out.print("Apakah Anda yakin ingin mengubah menu ini? (Ya/Tidak): ");
        String konfir = readYesNo();
        if (konfir.equalsIgnoreCase("ya")) {
            System.out.print("Nama baru (tekan enter untuk tidak mengubah): ");
            String namaBaru = input.nextLine().trim();
            if (!namaBaru.isEmpty()) target.nama = namaBaru;

            System.out.print("Harga baru (tekan enter untuk tidak mengubah): ");
            String hargaStr = input.nextLine().trim();
            if (!hargaStr.isEmpty()) {
                try {
                    double h = Double.parseDouble(hargaStr);
                    if (h >= 0) target.harga = h;
                } catch (NumberFormatException e) {
                    System.out.println("Input harga tidak valid. Harga tidak berubah.");
                }
            }

            System.out.print("Kategori baru (makanan/minuman) (tekan enter untuk tidak mengubah): ");
            String kat = input.nextLine().trim();
            if (!kat.isEmpty()) {
                if (kat.equalsIgnoreCase("makanan") || kat.equalsIgnoreCase("minuman")) {
                    target.kategori = kat;
                } else {
                    System.out.println("Kategori tidak valid. Kategori tidak diubah.");
                }
            }

            System.out.println("Perubahan disimpan.");
        } else {
            System.out.println("Tidak ada perubahan.");
        }
    }

    static void hapusMenu(ArrayList<Menu> daftarMenu) {
        if (daftarMenu.isEmpty()) {
            System.out.println("Daftar menu kosong.");
            return;
        }
        System.out.println("\n--- Hapus Menu ---");
        printMenuWithNumbers(daftarMenu);
        System.out.print("Pilih nomor menu yang ingin dihapus: ");
        int nomor = readIntInRange(1, daftarMenu.size());
        Menu target = daftarMenu.get(nomor - 1);
        System.out.println("Anda memilih: " + target);
        System.out.print("Apakah Anda yakin ingin menghapus menu ini? (Ya/Tidak): ");
        String konfir = readYesNo();
        if (konfir.equalsIgnoreCase("ya")) {
            daftarMenu.remove(nomor - 1);
            System.out.println("Menu dihapus.");
        } else {
            System.out.println("Tidak ada perubahan.");
        }
    }

    // ---------- UTIL ----------

    // menambah nomor pada menu
    static void printMenuWithNumbers(ArrayList<Menu> daftarMenu) {
        if (daftarMenu.isEmpty()) {
            System.out.println("[tidak ada menu]");
            return;
        }
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.println((i + 1) + ". " + daftarMenu.get(i));
        }
    }

    // Membaca integer dari angka minimal ke maksimal
    static int readIntInRange(int min, int max) {
        while (true) {
            try {
                String line = input.nextLine().trim();
                int val = Integer.parseInt(line);
                if (val < min || val > max) {
                    System.out.print("Masukan harus antara " + min + " sampai " + max + ". Coba lagi: ");
                } else {
                    return val;
                }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid. Masukkan angka: ");
            }
        }
    }

    
    static int readIntNonNegative() {
        while (true) {
            try {
                String line = input.nextLine().trim();
                int val = Integer.parseInt(line);
                if (val < 0) {
                    System.out.print("Masukan harus 0 atau lebih. Coba lagi: ");
                } else {
                    return val;
                }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid. Masukkan angka: ");
            }
        }
    }

    static double readDoublePositive() {
        while (true) {
            try {
                String line = input.nextLine().trim();
                double val = Double.parseDouble(line);
                if (val < 0) {
                    System.out.print("Masukan harus >= 0. Coba lagi: ");
                } else {
                    return val;
                }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid. Masukkan angka: ");
            }
        }
    }

    static String readYesNo() {
        while (true) {
            String s = input.nextLine().trim();
            if (s.equalsIgnoreCase("ya") || s.equalsIgnoreCase("y") ||
                s.equalsIgnoreCase("tidak") || s.equalsIgnoreCase("t") ||
                s.equalsIgnoreCase("no") || s.equalsIgnoreCase("n")) {
                // normalisasi ke "ya" atau "tidak"
                if (s.equalsIgnoreCase("ya") || s.equalsIgnoreCase("y")) return "ya";
                else return "tidak";
            } else {
                System.out.print("Mohon jawab 'Ya' atau 'Tidak': ");
            }
        }
    }

    static String readKategori() {
        while (true) {
            String k = input.nextLine().trim();
            if (k.equalsIgnoreCase("makanan") || k.equalsIgnoreCase("minuman")) return k;
            System.out.print("Kategori tidak valid. Masukkan 'makanan' atau 'minuman': ");
        }
    }
}
