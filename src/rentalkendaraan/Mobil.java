/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rentalkendaraan;

/**
 *
 * @author LENOVO
 */
// Subclass dari Kendaraan
public class Mobil extends Kendaraan {
    private int jumlahKursi;// atribut khusus Mobil

    // Constructor dengan memanggil constructor superclass
    public Mobil(String id, String merk, int jumlahKursi) {
        super(id, merk); 
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi() { 
        return jumlahKursi; 
    }

    public void setJumlahKursi(int jumlahKursi) { 
        this.jumlahKursi = jumlahKursi; 
    }

    // Override method info()
    @Override
    public void info() {
        super.info(); // panggil info() di superclass
        System.out.println("Jenis: Mobil, Jumlah Kursi: " + jumlahKursi);
    }
}

