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
// Strategy 1: Perhitungan sewa harian
public class SewaHarianStrategy implements PerhitunganSewaStrategy {

    @Override
    public double hitungTotal(double tarifPerHari, int lamaSewa) {
        // Rumus harian = tarif per hari x lama sewa
        return tarifPerHari * lamaSewa;
    }

    @Override
    public String getNamaStrategi() {
        return "Sewa Harian";
    }
}