/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkendaraan;

/**
 *
 * @author LENOVO
 */
// Relasi Composition: Penyewaan memiliki Pelanggan dan Kendaraan
public class Penyewaan {
    private Pelanggan pelanggan;
    private Kendaraan kendaraan;
    private String tanggal;

    // Constructor:
    public Penyewaan(Pelanggan pelanggan, Kendaraan kendaraan, String tanggal) {
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.tanggal = tanggal;

        // Composition: saat disewa, kendaraan menjadi tidak tersedia
        kendaraan.setTersedia(false);
    }

    // Menampilkan data penyewaan
    public void info() {
        System.out.println("=== Data Penyewaan ===");
        pelanggan.info();
        kendaraan.info();
        System.out.println("Tanggal: " + tanggal);
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }
}

