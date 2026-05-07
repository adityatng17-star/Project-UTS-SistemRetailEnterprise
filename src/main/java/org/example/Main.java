import java.util.ArrayList;
import java.util.Scanner;

class Produk {
    String nama;
    int stok;
    double harga;

    public Produk(String nama, int stok, double harga) {
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
    }
}

public class Main {
    static ArrayList<Produk> listProduk = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int menu;
        do {
            System.out.println("\n=== MODUL MANAJEMEN STOK RETAIL ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Semua Produk");
            System.out.println("3. Simulasi Pembelian");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1: tambahProduk(); break;
                case 2: tampilkanProduk(); break;
                case 3: simulasiPembelian(); break;
            }
        } while (menu != 4);
    }

    static void tambahProduk() {
        System.out.print("Nama Produk: ");
        String nama = input.nextLine();
        System.out.print("Stok Awal: ");
        int stok = input.nextInt();
        System.out.print("Harga: ");
        double harga = input.nextDouble();
        listProduk.add(new Produk(nama, stok, harga));
        System.out.println("Produk berhasil ditambahkan!");
    }

    static void tampilkanProduk() {
        System.out.println("\n--- Daftar Stok Barang ---");
        for (Produk p : listProduk) {
            System.out.println("Produk: " + p.nama + " | Stok: " + p.stok + " | Harga: " + p.harga);
        }
    }

    static void simulasiPembelian() {
        System.out.print("Masukkan nama produk yang dibeli: ");
        String cari = input.nextLine();
        for (Produk p : listProduk) {
            if (p.nama.equalsIgnoreCase(cari)) {
                if (p.stok > 0) {
                    p.stok -= 1;
                    System.out.println("Pembelian sukses! Sisa stok " + p.nama + ": " + p.stok);
                } else {
                    System.out.println("Maaf, stok habis!");
                }
                return;
            }
        }
        System.out.println("Produk tidak ditemukan.");
    }
}