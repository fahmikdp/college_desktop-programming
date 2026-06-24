// Kelas Kamar untuk merepresentasikan data kamar
class Kamar {
    int nomorKamar;
    String tipeKamar;
    double hargaPerMalam;
    boolean tersedia;

    public Kamar(int nomorKamar, String tipeKamar, double hargaPerMalam, boolean tersedia) {
        this.nomorKamar = nomorKamar;
        this.tipeKamar = tipeKamar;
        this.hargaPerMalam = hargaPerMalam;
        this.tersedia = tersedia;
    }
}

// Kelas Main untuk mengelola reservasi
public class HotelReservation {

    // Data kamar hotel (tanpa perulangan)
    static Kamar[] daftarKamar = {
        new Kamar(101, "Standar", 150000, true),
        new Kamar(102, "Superior", 200000, true),
        new Kamar(201, "Deluxe", 300000, true),
        new Kamar(301, "Suite", 500000, true)
    };

    public static void main(String[] args) {
        // Simulasi pemesanan (tanpa input scanner, biar fokus ke logika)
        // Pelanggan memesan 2 kamar: 101 dan 201
        int[] kamarDipesan = {101, 201};
        int[] lamaInap = {2, 1}; // kamar 101: 2 malam, kamar 201: 1 malam

        cetakStruk(kamarDipesan, lamaInap);
    }

    // Method untuk mencari kamar berdasarkan nomor
    public static Kamar cariKamar(int nomor) {
        if (daftarKamar[0].nomorKamar == nomor) return daftarKamar[0];
        else if (daftarKamar[1].nomorKamar == nomor) return daftarKamar[1];
        else if (daftarKamar[2].nomorKamar == nomor) return daftarKamar[2];
        else if (daftarKamar[3].nomorKamar == nomor) return daftarKamar[3];
        else return null;
    }

    // Method menghitung total biaya
    public static double hitungTotal(double[] subtotalPerKamar) {
        double total = 0;

        // Karena tidak boleh pakai perulangan, kita pakai if-else bertingkat
        if (subtotalPerKamar.length == 1) {
            total = subtotalPerKamar[0];
        } else if (subtotalPerKamar.length == 2) {
            total = subtotalPerKamar[0] + subtotalPerKamar[1];
        } else if (subtotalPerKamar.length == 3) {
            total = subtotalPerKamar[0] + subtotalPerKamar[1] + subtotalPerKamar[2];
        }

        return total;
    }

    // Method untuk mencetak struk reservasi
    public static void cetakStruk(int[] nomorKamar, int[] lamaMenginap) {
        System.out.println("======= STRUK RESERVASI HOTEL =======");
        double[] subtotal = new double[nomorKamar.length];

        // Tanpa perulangan, cek berdasarkan panjang array
        if (nomorKamar.length >= 1) {
            Kamar k1 = cariKamar(nomorKamar[0]);
            subtotal[0] = k1.hargaPerMalam * lamaMenginap[0];
            System.out.println("Kamar " + k1.nomorKamar + " (" + k1.tipeKamar + ")");
            System.out.println("  Lama Menginap: " + lamaMenginap[0] + " malam");
            System.out.println("  Harga per malam: Rp " + k1.hargaPerMalam);
            System.out.println("  Total kamar ini: Rp " + subtotal[0]);
            System.out.println();
        }

        if (nomorKamar.length >= 2) {
            Kamar k2 = cariKamar(nomorKamar[1]);
            subtotal[1] = k2.hargaPerMalam * lamaMenginap[1];
            System.out.println("Kamar " + k2.nomorKamar + " (" + k2.tipeKamar + ")");
            System.out.println("  Lama Menginap: " + lamaMenginap[1] + " malam");
            System.out.println("  Harga per malam: Rp " + k2.hargaPerMalam);
            System.out.println("  Total kamar ini: Rp " + subtotal[1]);
            System.out.println();
        }

        if (nomorKamar.length >= 3) {
            Kamar k3 = cariKamar(nomorKamar[2]);
            subtotal[2] = k3.hargaPerMalam * lamaMenginap[2];
            System.out.println("Kamar " + k3.nomorKamar + " (" + k3.tipeKamar + ")");
            System.out.println("  Lama Menginap: " + lamaMenginap[2] + " malam");
            System.out.println("  Harga per malam: Rp " + k3.hargaPerMalam);
            System.out.println("  Total kamar ini: Rp " + subtotal[2]);
            System.out.println();
        }

        double totalSebelumPajak = hitungTotal(subtotal);
        double pajak = totalSebelumPajak * 0.10;
        double biayaLayanan = 50000 * nomorKamar.length;
        double totalSetelahPajak = totalSebelumPajak + pajak + biayaLayanan;

        System.out.println("Subtotal: Rp " + totalSebelumPajak);
        System.out.println("Pajak (10%): Rp " + pajak);
        System.out.println("Biaya Layanan (" + nomorKamar.length + " kamar): Rp " + biayaLayanan);

        // Diskon & penawaran khusus
        if (totalSebelumPajak > 500000) {
            double diskon = totalSetelahPajak * 0.15;
            totalSetelahPajak -= diskon;
            System.out.println("Diskon 15%: -Rp " + diskon);
            System.out.println("TOTAL AKHIR: Rp " + totalSetelahPajak);
            System.out.println("Bonus: Gratis Sarapan");
        } else if (totalSebelumPajak > 300000) {
            System.out.println("Bonus: Gratis Sarapan");
            System.out.println("TOTAL AKHIR: Rp " + totalSetelahPajak);
        } else {
            System.out.println("TOTAL AKHIR: Rp " + totalSetelahPajak);
        }

        System.out.println("=====================================");
    }
}
