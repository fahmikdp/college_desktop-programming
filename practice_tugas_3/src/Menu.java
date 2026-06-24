import java.util.*;
import java.io.*;

public class Menu {
    private ArrayList<MenuItem> items = new ArrayList<>();

    public void tambahItem(MenuItem item) {
        items.add(item);
    }

    public void tampilMenu() {
        if (items.isEmpty()) {
            System.out.println("Menu kosong.");
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.print((i+1) + ". ");
            items.get(i).tampilMenu();
        }
    }

    public MenuItem getItem(int index) throws Exception {
        if (index < 0 || index >= items.size()) {
            throw new Exception("Item tidak ditemukan!");
        }
        return items.get(index);
    }

    // SIMPAN MENU KE FILE
    public void simpanKeFile() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("menu.txt"));
        for (MenuItem mi : items) {
            if (mi instanceof Makanan) {
                bw.write("M;"+mi.getNama()+";"+mi.getHarga()+";");
                bw.write(((Makanan) mi).toString());
            }
        }
        bw.close();
    }
}
