import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori; // "Makanan" atau "Minuman"

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class Restoran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Data Menu ---
        Menu m1 = new Menu("Nasi Goreng", 25000, "Makanan");
        Menu m2 = new Menu("Ayam Bakar", 30000, "Makanan");
        Menu m3 = new Menu("Mie Ayam", 20000, "Makanan");
        Menu m4 = new Menu("Sate Ayam", 35000, "Makanan");
        Menu m5 = new Menu("Es Teh", 8000, "Minuman");
        Menu m6 = new Menu("Jus Jeruk", 12000, "Minuman");
        Menu m7 = new Menu("Air Mineral", 6000, "Minuman");
        Menu m8 = new Menu("Kopi Hitam", 10000, "Minuman");

        // --- Tampilkan Menu ---
        System.out.println("=== MENU RESTORAN ===");
        System.out.println("-- Makanan --");
        System.out.println(m1.nama + " : Rp " + m1.harga);
        System.out.println(m2.nama + " : Rp " + m2.harga);
        System.out.println(m3.nama + " : Rp " + m3.harga);
        System.out.println(m4.nama + " : Rp " + m4.harga);

        System.out.println("-- Minuman --");
        System.out.println(m5.nama + " : Rp " + m5.harga);
        System.out.println(m6.nama + " : Rp " + m6.harga);
        System.out.println(m7.nama + " : Rp " + m7.harga);
        System.out.println(m8.nama + " : Rp " + m8.harga);

        // --- Input Pemesanan ---
        System.out.println("\n=== PEMESANAN ===");
        System.out.print("Masukkan jumlah menu yang ingin dipesan (1-4): ");
        int jumlahPesanan = input.nextInt();
        input.nextLine();

        String p1 = "", p2 = "", p3 = "", p4 = "";
        int j1 = 0, j2 = 0, j3 = 0, j4 = 0;

        if (jumlahPesanan >= 1) {
            System.out.print("Pesanan 1 (contoh: Nasi Goreng = 2): ");
            String data1 = input.nextLine();
            String[] d1 = data1.split("=");
            p1 = d1[0].trim();
            j1 = Integer.parseInt(d1[1].trim());
        }
        if (jumlahPesanan >= 2) {
            System.out.print("Pesanan 2: ");
            String data2 = input.nextLine();
            String[] d2 = data2.split("=");
            p2 = d2[0].trim();
            j2 = Integer.parseInt(d2[1].trim());
        }
        if (jumlahPesanan >= 3) {
            System.out.print("Pesanan 3: ");
            String data3 = input.nextLine();
            String[] d3 = data3.split("=");
            p3 = d3[0].trim();
            j3 = Integer.parseInt(d3[1].trim());
        }
        if (jumlahPesanan == 4) {
            System.out.print("Pesanan 4: ");
            String data4 = input.nextLine();
            String[] d4 = data4.split("=");
            p4 = d4[0].trim();
            j4 = Integer.parseInt(d4[1].trim());
        }

        // --- Hitung Total ---
        double subtotal = 0;
        boolean adaMinuman = false;

        subtotal += hitungHarga(p1, j1, m1, m2, m3, m4, m5, m6, m7, m8);
        adaMinuman = adaMinuman || cekMinuman(p1, m5, m6, m7, m8);

        subtotal += hitungHarga(p2, j2, m1, m2, m3, m4, m5, m6, m7, m8);
        adaMinuman = adaMinuman || cekMinuman(p2, m5, m6, m7, m8);

        subtotal += hitungHarga(p3, j3, m1, m2, m3, m4, m5, m6, m7, m8);
        adaMinuman = adaMinuman || cekMinuman(p3, m5, m6, m7, m8);

        subtotal += hitungHarga(p4, j4, m1, m2, m3, m4, m5, m6, m7, m8);
        adaMinuman = adaMinuman || cekMinuman(p4, m5, m6, m7, m8);

        // --- Diskon / Promo ---
        double diskon = 0;
        double pajak = 0.1;
        double pelayanan = 20000;
        double totalBayar;

        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Subtotal: Rp " + subtotal);

        if (subtotal > 100000) {
            diskon = subtotal * 0.1;
            System.out.println("Diskon 10%: -Rp " + diskon);
        } else if (subtotal > 50000 && adaMinuman) {
            System.out.println("Promo: Beli 1 Gratis 1 untuk minuman diterapkan!");
        }

        double setelahDiskon = subtotal - diskon;
        double pajakTotal = setelahDiskon * pajak;
        totalBayar = setelahDiskon + pajakTotal + pelayanan;

        System.out.println("Pajak (10%): Rp " + pajakTotal);
        System.out.println("Biaya Pelayanan: Rp " + pelayanan);
        System.out.println("------------------------------");
        System.out.println("TOTAL BAYAR: Rp " + totalBayar);
        System.out.println("==============================");
        System.out.println("Terima kasih telah memesan di restoran kami!");
    }

    // --- Method bantu (boleh digunakan karena bukan loop) ---
    public static double hitungHarga(
        String nama, 
        int jumlah, 
        Menu m1, 
        Menu m2, 
        Menu m3, 
        Menu m4, 
        Menu m5, 
        Menu m6, 
        Menu m7, 
        Menu m8
        ) {
        if (nama.equalsIgnoreCase(m1.nama)) return m1.harga * jumlah;
        else if (nama.equalsIgnoreCase(m2.nama)) return m2.harga * jumlah;
        else if (nama.equalsIgnoreCase(m3.nama)) return m3.harga * jumlah;
        else if (nama.equalsIgnoreCase(m4.nama)) return m4.harga * jumlah;
        else if (nama.equalsIgnoreCase(m5.nama)) return m5.harga * jumlah;
        else if (nama.equalsIgnoreCase(m6.nama)) return m6.harga * jumlah;
        else if (nama.equalsIgnoreCase(m7.nama)) return m7.harga * jumlah;
        else if (nama.equalsIgnoreCase(m8.nama)) return m8.harga * jumlah;
        else return 0;
    }

    public static boolean cekMinuman(String nama, Menu m5, Menu m6, Menu m7, Menu m8) {
        return nama.equalsIgnoreCase(m5.nama) ||
               nama.equalsIgnoreCase(m6.nama) ||
               nama.equalsIgnoreCase(m7.nama) ||
               nama.equalsIgnoreCase(m8.nama);
    }
}
