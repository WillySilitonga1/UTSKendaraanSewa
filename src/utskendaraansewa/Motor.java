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
// Class Motor turunan dari Kendaraan
public class Motor extends Kendaraan {

    public Motor(String nama, String platNomor, double tarifPerHari) {
        super(nama, platNomor, tarifPerHari);
    }

    @Override
    public String getJenisKendaraan() {
        return "Motor";
    }
}