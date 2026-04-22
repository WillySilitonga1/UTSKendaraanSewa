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
// Class Bus turunan dari Kendaraan
public class Bus extends Kendaraan {

    public Bus(String nama, String platNomor, double tarifPerHari) {
        super(nama, platNomor, tarifPerHari);
    }

    @Override
    public String getJenisKendaraan() {
        return "Bus";
    }
}
