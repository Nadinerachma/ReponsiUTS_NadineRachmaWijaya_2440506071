/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reponsiuts_nadinerachmawijaya;

/**
 *
 * @author user
 */
public class Elektronik extends Produk {
    private int garansi; //dalam tahun

    //konstruktor Elektronik memanggil konstruktor Produk dengan "super"
    public Elektronik(String namaProduk, double harga, int garansi) {
        super(namaProduk, harga);
        this.garansi = garansi;
    }

    //getter dan Setter untuk garansi
    public int getGaransi() {
        return garansi;
    }

    public void setGaransi(int garansi) {
        this.garansi = garansi;
    }

    //override method tampilkanInfo() dari kelas induk
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); //panggil versi induk
        System.out.println("Garansi: " + garansi + " tahun");
    }
}
