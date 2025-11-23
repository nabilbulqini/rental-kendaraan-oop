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
public class Motor extends Kendaraan {
    private int cc; // atribut khusus Motor

    public Motor(String id, String merk, int cc) {
        super(id, merk);
        this.cc = cc;
    }

    public int getCc() { 
        return cc; 
    }

    public void setCc(int cc) { 
        this.cc = cc; 
    }

     // Override method info()
    @Override
    public void info() {
        super.info(); // panggil info() di superclass
        System.out.println("Jenis: Motor, CC: " + cc);
    }
}
