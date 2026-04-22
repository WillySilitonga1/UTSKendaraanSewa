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

// Strategy 3: Perhitungan sewa bulanan
public class SewaBulananStrategy implements PerhitunganSewaStrategy {

    @Override
    public double hitungTotal(double tarifPerHari, int lamaSewa) {
        // Rumus dasar
        double total = tarifPerHari * lamaSewa;

        // Diskon 20% untuk bulanan
        return total - (total * 0.20);
    }

    @Override
    public String getNamaStrategi() {
        return "Sewa Bulanan";
    }
}