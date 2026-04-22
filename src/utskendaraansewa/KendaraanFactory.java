/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utskendaraansewa;

/**
 *
 * @WillyBook
 */

// Factory Class untuk membuat object kendaraan
// Sesuai soal: object tidak dibuat langsung di main
public class KendaraanFactory {

    // Method create sesuai ketentuan soal
    public static Kendaraan create(String jenis, String nama, String platNomor, double tarifPerHari) {
        if (jenis.equalsIgnoreCase("mobil")) {
            return new Mobil(nama, platNomor, tarifPerHari);
        } else if (jenis.equalsIgnoreCase("motor")) {
            return new Motor(nama, platNomor, tarifPerHari);
        } else if (jenis.equalsIgnoreCase("bus")) {
            return new Bus(nama, platNomor, tarifPerHari);
        } else {
            return null;
        }
    }
}