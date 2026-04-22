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
// Interface Strategy
// Digunakan untuk menghitung total biaya sewa
public interface PerhitunganSewaStrategy {
    double hitungTotal(double tarifPerHari, int lamaSewa);
    String getNamaStrategi();
}