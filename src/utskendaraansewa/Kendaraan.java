/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utskendaraansewa;

/**
 *
 * @willybook
 */
// Class induk untuk semua jenis kendaraan
public abstract class Kendaraan {
    protected String nama;
    protected String platNomor;
    protected double tarifPerHari;

    // Constructor
    public Kendaraan(String nama, String platNomor, double tarifPerHari) {
        this.nama = nama;
        this.platNomor = platNomor;
        this.tarifPerHari = tarifPerHari;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public double getTarifPerHari() {
        return tarifPerHari;
    }

    // Method abstract agar tiap turunan punya jenis kendaraan masing-masing
    public abstract String getJenisKendaraan();

    // Menampilkan info kendaraan
    public void tampilkanInfo() {
        System.out.println("Jenis Kendaraan : " + getJenisKendaraan());
        System.out.println("Nama Kendaraan  : " + nama);
        System.out.println("Plat Nomor      : " + platNomor);
        System.out.println("Tarif per Hari  : Rp " + tarifPerHari);
    }
}