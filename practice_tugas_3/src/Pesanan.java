import java.util.*;
import java.io.*;

public class Pesanan {
    private ArrayList<MenuItem> pesanan = new ArrayList<>();

    public void tambah(MenuItem item) {
        pesanan.add(item);
    }

    public double hitungTotal() {
        double total = 0;
        double diskon = 0;

        for (MenuItem mi : pesanan) {
            if (mi instanceof Diskon) {
                diskon += ((Diskon) mi).getPersenDiskon();
            } else {
                total += mi.getHarga();
            }
        }

        if (diskon > 0) {
            total = total - (total * diskon / 100);
        }

        return total;
    }

    public void cetakStruk() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("struk.txt"));
        bw.write("==== STRUK PEMBAYARAN ====\n");

        for (MenuItem mi : pesanan) {
            if (mi instanceof Diskon) {
                bw.write(mi.getNama() + " (Diskon " + ((Diskon) mi).getPersenDiskon() + "%)\n");
            } else {
                bw.write(mi.getNama() + " - Rp" + mi.getHarga() + "\n");
            }
        }

        bw.write("TOTAL: Rp" + hitungTotal());
        bw.close();
    }
}
