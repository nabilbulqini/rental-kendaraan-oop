/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package rentalkendaraan;

/**
 *
 * @author LENOVO
 */
// main class
import java.util.*;

public class RentalKendaraan {

    // ArrayList untuk menyimpan list kendaraan dan penyewaan
    static ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    static ArrayList<Penyewaan> daftarSewa = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih;

        // Menu utama program
        do {
            System.out.println("=== MENU RENTAL KENDARAAN ===");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Semua Kendaraan");
            System.out.println("3. Cari Kendaraan");
            System.out.println("4. Sewa Kendaraan");
            System.out.println("5. Cek Status Kendaraan");
            System.out.println("6. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> tambahKendaraan(sc);
                case 2 -> tampilKendaraan();
                case 3 -> cariKendaraan(sc);
                case 4 -> sewaKendaraan(sc);
                case 5 -> cekStatus(sc);
                case 6 -> System.out.println("Keluar...");
                default -> System.out.println("Pilihan salah!");
            }
        } while (pilih != 6);
    }

    // Menu untuk menambah kendaraan
    static void tambahKendaraan(Scanner sc) {
        System.out.println("1. Mobil  | 2. Motor");
        int jenis = sc.nextInt();
        sc.nextLine();

        System.out.print("ID Kendaraan: ");
        String id = sc.nextLine();
        System.out.print("Merk: ");
        String merk = sc.nextLine();

        // Jika user memilih mobil
        if (jenis == 1) {
            System.out.print("Jumlah Kursi: ");
            int kursi = sc.nextInt();
            daftarKendaraan.add(new Mobil(id, merk, kursi));
        // Jika user memilih motor
        } else if (jenis == 2) {
            System.out.print("CC Motor: ");
            int cc = sc.nextInt();
            daftarKendaraan.add(new Motor(id, merk, cc));
        }

        System.out.println("Kendaraan berhasil ditambah!");
    }
    
    // Menampilkan seluruh kendaraan
    static void tampilKendaraan() {
        for (Kendaraan k : daftarKendaraan) {
            k.info();
            System.out.println();
        }
    }

    // Mencari kendaraan berdasarkan ID
    static void cariKendaraan(Scanner sc) {
        System.out.print("Masukkan ID: ");
        String id = sc.nextLine();

        for (Kendaraan k : daftarKendaraan) {
            if (k.getId().equals(id)) {
                k.info();
                return;
            }
        }
        System.out.println("Tidak ditemukan!");
    }

    // Menyewa kendaraan
    static void sewaKendaraan(Scanner sc) {
        System.out.print("Masukkan ID Kendaraan: ");
        String id = sc.nextLine();

        Kendaraan target = null;
        // Cari kendaraan yang tersedia
        for (Kendaraan k : daftarKendaraan) {
            if (k.getId().equals(id) && k.isTersedia()) {
                target = k;
                break;
            }
        }

        if (target == null) {
            System.out.println("Kendaraan tidak tersedia!");
            return;
        }

        // Input data pelanggan
        System.out.print("Nama Penyewa: ");
        String nama = sc.nextLine();
        System.out.print("NIK: ");
        String nik = sc.nextLine();
        Pelanggan p = new Pelanggan(nama, nik);

        System.out.print("Tanggal Sewa: ");
        String tgl = sc.nextLine();

        daftarSewa.add(new Penyewaan(p, target, tgl));
        System.out.println("Sewa berhasil!");
    }

    // Mengecek status kendaraan
    static void cekStatus(Scanner sc) {
        System.out.print("Masukkan ID Kendaraan: ");
        String id = sc.nextLine();

        for (Kendaraan k : daftarKendaraan) {
            if (k.getId().equals(id)) {
                System.out.println(k.isTersedia() ? "Tersedia" : "Sedang disewa");
                return;
            }
        }
        System.out.println("Tidak ditemukan!");
    }
}

