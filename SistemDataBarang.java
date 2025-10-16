import java.util.ArrayList;
import java.util.Scanner;

class Barang {
    String nama;
    double harga;
    int stok;

    public Barang(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    @Override
    public String toString() {
        return "Nama: " + nama + ", Harga: " + harga + ", Stok: " + stok;
    }
}

public class SistemDataBarang {
    static ArrayList<Barang> daftarBarang = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== SISTEM DATA BARANG ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Ubah Stok");
            System.out.println("3. Hapus Barang");
            System.out.println("4. Tampilkan Seluruh Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer

            switch (pilihan) {
                case 1:
                    tambahBarang();
                    break;
                case 2:
                    ubahStok();
                    break;
                case 3:
                    hapusBarang();
                    break;
                case 4:
                    tampilkanData();
                    break;
                case 5:
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
    }

    static void tambahBarang() {
        System.out.print("Masukkan nama barang: ");
        String nama = input.nextLine();
        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();
        System.out.print("Masukkan stok barang: ");
        int stok = input.nextInt();
        input.nextLine();

        daftarBarang.add(new Barang(nama, harga, stok));
        System.out.println("Barang berhasil ditambahkan!");
    }

    static void ubahStok() {
        tampilkanData();
        if (daftarBarang.isEmpty()) return;

        System.out.print("Masukkan nama barang yang ingin diubah stoknya: ");
        String nama = input.nextLine();

        for (Barang b : daftarBarang) {
            if (b.nama.equalsIgnoreCase(nama)) {
                System.out.print("Masukkan stok baru: ");
                b.stok = input.nextInt();
                input.nextLine();
                System.out.println("Stok berhasil diubah!");
                return;
            }
        }
        System.out.println("Barang tidak ditemukan!");
    }

    static void hapusBarang() {
        tampilkanData();
        if (daftarBarang.isEmpty()) return;

        System.out.print("Masukkan nama barang yang ingin dihapus: ");
        String nama = input.nextLine();

        for (int i = 0; i < daftarBarang.size(); i++) {
            if (daftarBarang.get(i).nama.equalsIgnoreCase(nama)) {
                daftarBarang.remove(i);
                System.out.println("Barang berhasil dihapus!");
                return;
            }
        }
        System.out.println("Barang tidak ditemukan!");
    }

    static void tampilkanData() {
        if (daftarBarang.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        System.out.println("\n=== DAFTAR BARANG ===");
        for (Barang b : daftarBarang) {
            System.out.println(b);
        }
    }
}