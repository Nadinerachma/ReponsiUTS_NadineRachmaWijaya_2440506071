/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reponsiuts_nadinerachmawijaya;

/**
 *
 * @author user
 */
public class PegawaiTetap extends Pegawai {
    private double tunjangan;

    // Konstruktor PegawaiTetap
    public PegawaiTetap(String namaPegawai, double gaji, double tunjangan) {
        super(namaPegawai, gaji); // panggil konstruktor dari Pegawai
        this.tunjangan = tunjangan;
    }

    // Getter dan Setter untuk tunjangan
    public double getTunjangan() {
        return tunjangan;
    }

    public void setTunjangan(double tunjangan) {
        this.tunjangan = tunjangan;
    }

    // Override tampilkanInfo() agar menampilkan juga tunjangan
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tunjangan: " + tunjangan);
    }
}
