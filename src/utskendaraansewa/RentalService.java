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

// Class ini bertanggung jawab untuk proses rental
// Ini menunjukkan SRP karena fokusnya hanya pada proses rental
public class RentalService {
    private Kendaraan kendaraan;
    private PerhitunganSewaStrategy strategy;
    private int lamaSewa;

    public RentalService(Kendaraan kendaraan, PerhitunganSewaStrategy strategy, int lamaSewa) {
        this.kendaraan = kendaraan;
        this.strategy = strategy;
        this.lamaSewa = lamaSewa;
    }

    // Method untuk menghitung total biaya
    public double prosesRental() {
        return strategy.hitungTotal(kendaraan.getTarifPerHari(), lamaSewa);
    }

    // Method untuk menampilkan hasil rental
    public void tampilkanHasil() {
        double totalBayar = prosesRental();

        System.out.println("\n===== HASIL PENYEWAAN =====");
        kendaraan.tampilkanInfo();
        System.out.println("Jenis Proses     : " + strategy.getNamaStrategi());
        System.out.println("Lama Sewa        : " + lamaSewa + " hari");
        System.out.println("Total Bayar      : Rp " + totalBayar);
    }
}