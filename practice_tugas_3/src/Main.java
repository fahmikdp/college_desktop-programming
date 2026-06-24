import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        Pesanan pesanan = new Pesanan();

        int pilih;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Tambah Item Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Tambah Pesanan");
            System.out.println("4. Hitung Total");
            System.out.println("5. Cetak Struk");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();

            switch (pilih) {
                case 1:
                    System.out.println("1. Makanan");
                    System.out.println("2. Minuman");
                    System.out.println("3. Diskon");
                    int type = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        System.out.print("Nama makanan: ");
                        String nm = sc.nextLine();
                        System.out.print("Harga: ");
                        double h = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Jenis: ");
                        String jm = sc.nextLine();

                        menu.tambahItem(new Makanan(nm, h, jm));
                    }
                    else if (type == 2){
                        System.out.print("Nama minuman: ");
                        String nm = sc.nextLine();
                        System.out.print("Harga: ");
                        double h = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Jenis: ");
                        String jm = sc.nextLine();

                        menu.tambahItem(new Minuman(nm, h, jm));
                    }
                    else {
                        System.out.print("Nama diskon: ");
                        String nm = sc.nextLine();
                        System.out.print("Persen diskon: ");
                        double d = sc.nextDouble();

                        menu.tambahItem(new Diskon(nm, d));
                    }
                    break;

                case 2:
                    menu.tampilMenu();
                    break;

                case 3:
                    try {
                        menu.tampilMenu();
                        System.out.print("Pilih nomor item: ");
                        int idx = sc.nextInt() - 1;
                        pesanan.tambah(menu.getItem(idx));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Total: Rp" + pesanan.hitungTotal());
                    break;

                case 5:
                    try {
                        pesanan.cetakStruk();
                        System.out.println("Struk tersimpan di struk.txt");
                    } catch (Exception e) {
                        System.out.println("Gagal mencetak struk!");
                    }
                    break;
            }

        } while (pilih != 6);
    }
}
