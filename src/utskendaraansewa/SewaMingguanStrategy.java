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
// Strategy 2: Perhitungan sewa mingguan
public class SewaMingguanStrategy implements PerhitunganSewaStrategy {

    @Override
    public double hitungTotal(double tarifPerHari, int lamaSewa) {
        // Rumus dasar
        double total = tarifPerHari * lamaSewa;

        // Diskon 10% untuk mingguan
        return total - (total * 0.10);
    }

    @Override
    public String getNamaStrategi() {
        return "Sewa Mingguan";
    }
}