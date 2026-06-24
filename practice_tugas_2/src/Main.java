import java.util.Scanner;

class Menu {
    String nama;
    int harga;
    String kategori; // "Makanan" atau "Minuman"

    public Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Main {

    static Menu[] daftarMenu = new Menu[100];
    static int jumlahMenu = 0;

    static Menu[] pesanan = new Menu[100];
    static int[] jumlahPesanan = new int[100];
    static int jumlahItemPesanan = 0;

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Tambahkan menu awal
        tambahMenuAwal();

        int pilihan;

        do {
            System.out.println("\n=== MENU UTAMA RESTORAN ===");
            System.out.println("1. Menu Pelanggan (Pemesanan)");
            System.out.println("2. Menu Pengelolaan Restoran");
            System.out.println("3. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    menuPelanggan();
                    break;
                case 2:
                    menuPengelolaan();
                    break;
                case 3:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 3);
    }

    // -------------------------------------------------------
    // DATA AWAL
    // -------------------------------------------------------
    static void tambahMenuAwal() {
        // Makanan
        daftarMenu[jumlahMenu++] = new Menu("Nasi Goreng", 25000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Mie Goreng", 20000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[jumlahMenu++] = new Menu("Sate Ayam", 35000, "Makanan");

        // Minuman
        daftarMenu[jumlahMenu++] = new Menu("Es Teh", 8000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Es Jeruk", 10000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Kopi Hitam", 12000, "Minuman");
        daftarMenu[jumlahMenu++] = new Menu("Jus Mangga", 15000, "Minuman");
    }

    // -------------------------------------------------------
    // MENU PELANGGAN
    // -------------------------------------------------------
    static void menuPelanggan() {
        pesananKosong();

        while (true) {
            System.out.println("\n=== MENU PEMESANAN ===");
            tampilkanMenu();
            System.out.print("Masukkan nama menu yang ingin dipesan (ketik 'selesai' untuk selesai): ");
            String nama = input.nextLine();

            if (nama.equalsIgnoreCase("selesai")) break;

            Menu menuDipilih = cariMenu(nama);
            if (menuDipilih == null) {
                System.out.println("Menu tidak ditemukan! Coba lagi.");
                continue;
            }

            System.out.print("Jumlah: ");
            int jml = input.nextInt();
            input.nextLine();

            pesanan[jumlahItemPesanan] = menuDipilih;
            jumlahPesanan[jumlahItemPesanan] = jml;
            jumlahItemPesanan++;

            System.out.println("Ditambahkan!");
        }

        cetakStruk();
    }

    // -------------------------------------------------------
    // MENU PENGELOLAAN
    // -------------------------------------------------------
    static void menuPengelolaan() {
        int pilih;

        do {
            System.out.println("\n=== MENU PENGELOLAAN ===");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Menu Baru");
            System.out.println("3. Ubah Harga Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    tampilkanMenu();
                    break;
                case 2:
                    tambahMenuBaru();
                    break;
                case 3:
                    ubahHargaMenu();
                    break;
                case 4:
                    hapusMenu();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 5);
    }

    // -------------------------------------------------------
    // TAMBAH MENU BARU
    // -------------------------------------------------------
    static void tambahMenuBaru() {
        System.out.print("Nama menu baru: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        int harga = input.nextInt();
        input.nextLine();
        System.out.print("Kategori (Makanan/Minuman): ");
        String kategori = input.nextLine();

        daftarMenu[jumlahMenu++] = new Menu(nama, harga, kategori);
        System.out.println("Menu berhasil ditambahkan!");
    }

    // -------------------------------------------------------
    // UBAH HARGA MENU
    // -------------------------------------------------------
    static void ubahHargaMenu() {
        tampilkanMenu();
        System.out.print("Masukkan nama menu yang ingin diubah: ");
        String nama = input.nextLine();

        Menu m = cariMenu(nama);

        if (m == null) {
            System.out.println("Menu tidak ditemukan!");
            return;
        }

        System.out.print("Yakin ubah harga? (Ya/Tidak): ");
        String konfirmasi = input.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            System.out.print("Harga baru: ");
            m.harga = input.nextInt();
            input.nextLine();
            System.out.println("Harga berhasil diubah.");
        } else {
            System.out.println("Dibatalkan.");
        }
    }

    // -------------------------------------------------------
    // HAPUS MENU
    // -------------------------------------------------------
    static void hapusMenu() {
        tampilkanMenu();
        System.out.print("Masukkan nama menu yang ingin dihapus: ");
        String nama = input.nextLine();

        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].nama.equalsIgnoreCase(nama)) {
                System.out.print("Yakin hapus? (Ya/Tidak): ");
                String konfirmasi = input.nextLine();

                if (konfirmasi.equalsIgnoreCase("Ya")) {
                    for (int j = i; j < jumlahMenu - 1; j++) {
                        daftarMenu[j] = daftarMenu[j + 1];
                    }
                    jumlahMenu--;
                    System.out.println("Menu berhasil dihapus.");
                } else {
                    System.out.println("Dibatalkan.");
                }
                return;
            }
        }
        System.out.println("Menu tidak ditemukan.");
    }

    // -------------------------------------------------------
    // FUNGSI TAMBAHAN
    // -------------------------------------------------------
    static Menu cariMenu(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].nama.equalsIgnoreCase(nama)) {
                return daftarMenu[i];
            }
        }
        return null;
    }

    static void tampilkanMenu() {
        System.out.println("\n--- MAKANAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equalsIgnoreCase("Makanan")) {
                System.out.println(daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
            }
        }

        System.out.println("\n--- MINUMAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (daftarMenu[i].kategori.equalsIgnoreCase("Minuman")) {
                System.out.println(daftarMenu[i].nama + " - Rp " + daftarMenu[i].harga);
            }
        }
    }

    static void pesananKosong() {
        jumlahItemPesanan = 0;
    }

    // -------------------------------------------------------
    // CETAK STRUK
    // -------------------------------------------------------
    static void cetakStruk() {
        System.out.println("\n====== STRUK PEMBAYARAN ======");

        int subtotal = 0;
        int totalMinuman = 0;

        for (int i = 0; i < jumlahItemPesanan; i++) {
            Menu m = pesanan[i];
            int jml = jumlahPesanan[i];
            int total = m.harga * jml;

            System.out.println(m.nama + " x" + jml + " = Rp " + total);

            subtotal += total;

            if (m.kategori.equalsIgnoreCase("Minuman")) {
                totalMinuman += jml;
            }
        }

        System.out.println("Subtotal: Rp " + subtotal);

        // PROMO DISKON
        double diskon = 0;

        if (subtotal > 100000) {
            diskon = subtotal * 0.1;
            System.out.println("Diskon 10%: -Rp " + (int) diskon);
        }

        // PROMO B1G1 MINUMAN
        int gratisMinuman = 0;
        if (subtotal > 50000) {
            gratisMinuman = totalMinuman / 2;
            System.out.println("Promo Beli 1 Gratis 1 Minuman: Gratis " + gratisMinuman + " minuman");
        }

        double setelahDiskon = subtotal - diskon;

        // Pajak 10%
        double pajak = setelahDiskon * 0.1;

        // Biaya pelayanan
        int biayaPelayanan = 20000;

        double totalAkhir = setelahDiskon + pajak + biayaPelayanan;

        System.out.println("Pajak 10%: Rp " + (int) pajak);
        System.out.println("Biaya Pelayanan: Rp " + biayaPelayanan);
        System.out.println("TOTAL BAYAR: Rp " + (int) totalAkhir);

        System.out.println("==============================");
    }
}

