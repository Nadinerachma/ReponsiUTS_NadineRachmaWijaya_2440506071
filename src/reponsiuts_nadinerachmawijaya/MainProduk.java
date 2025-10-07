/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reponsiuts_nadinerachmawijaya;

/**
 *
 * @author user
 */
public class MainProduk {
    public static void main(String[] args) {

        //membuat dua objek produk dengan tipe data induk (polimorfisme)
        Produk produk1 = new Elektronik("Keyboard", 150000, 1);
        Produk produk2 = new Makanan("Snack", 5000, "2025-10-5");

        Pegawai pegawai1 = new PegawaiTetap("Nadine Rachma Wijaya", 5000000, 1000000);
        Pegawai pegawai2 = new PegawaiKontrak("Harris Caine", 3000000, 12);

        System.out.println("Output Produk");
        produk1.tampilkanInfo(); //panggil method sesuai tipe objek (Elektronik)
        System.out.println();
        produk2.tampilkanInfo(); //panggil method sesuai tipe objek (Makanan)
        System.out.println();

        System.out.println("Output Pegawai");
        pegawai1.tampilkanInfo(); //menampilkan data pegawai tetap
        System.out.println();
        pegawai2.tampilkanInfo(); //menampilkan data pegawai kontrak
    }
}
