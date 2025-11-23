/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkendaraan;

/**
 *
 * @author LENOVO
 */
// Class untuk menyimpan data pelanggan (relasi dengan Penyewaan)
public class Pelanggan {
    private String nama;
    private String nik;

    // Constructor berparameter
    public Pelanggan(String nama, String nik) {
        this.nama = nama;
        this.nik = nik;
    }

    // Getter dan Setter (Encapsulation)
    public String getNama() { 
        return nama; 
    }

    public String getNik() { 
        return nik; 
    }

    public void setNama(String nama) { 
        this.nama = nama; 
    }

    // Menampilkan info pelanggan
    public void info() {
        System.out.println("Pelanggan: " + nama + " (NIK: " + nik + ")");
    }
}
