/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkendaraan;

/**
 *
 * @author LENOVO
 */
// Superclass yang menjadi dasar bagi Mobil dan Motor
public class Kendaraan {
    // Atribut private (enkapsulasi)
    private String id;
    private String merk;
    private boolean tersedia;
    
    // Constructor berparameter
    public Kendaraan(String id, String merk) {
        this.id = id;
        this.merk = merk;
        this.tersedia = true; // default: kendaraan baru selalu tersedia
    }

    // Getter dan Setter (Encapsulation)
    public String getId() { return id; }
    public String getMerk() { return merk; }
    public boolean isTersedia() { return tersedia; }

    public void setMerk(String merk) { this.merk = merk; }
    public void setTersedia(boolean status) { this.tersedia = status; }
    
    // Method menampilkan info kendaraan
    public void info() {
        System.out.println("ID: " + id + ", Merk: " + merk + ", Tersedia: " + tersedia);
    }
}

