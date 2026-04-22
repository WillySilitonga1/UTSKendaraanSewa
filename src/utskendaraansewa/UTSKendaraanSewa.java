/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utskendaraansewa;
import java.util.Scanner;

// Class utama untuk menjalankan program
public class UTSKendaraanSewa {
    public static void main(String[] args) {
        // Variabel input user
        try (Scanner input = new Scanner(System.in)) {
            // Variabel input user
            String jenisKendaraan;
            String namaKendaraan;
            String platNomor;
            double tarifPerHari;
            int pilihanProses;
            int lamaSewa;
            
            System.out.println("========================================");
            System.out.println("     SISTEM PENYEWAAN KENDARAAN");
            System.out.println("========================================");
            
            // Input jenis kendaraan
            System.out.print("Masukkan jenis kendaraan (mobil/motor/bus): ");
            jenisKendaraan = input.nextLine();
            
            // Input nama kendaraan
            System.out.print("Masukkan nama kendaraan: ");
            namaKendaraan = input.nextLine();
            
            // Input plat nomor
            System.out.print("Masukkan plat nomor: ");
            platNomor = input.nextLine();
            
            // Input tarif
            System.out.print("Masukkan tarif per hari: ");
            tarifPerHari = input.nextDouble();
            
            // Object kendaraan dibuat lewat Factory, bukan langsung di main
            Kendaraan kendaraan = KendaraanFactory.create(jenisKendaraan, namaKendaraan, platNomor, tarifPerHari);
            
            // Validasi jika jenis kendaraan tidak sesuai
            if (kendaraan == null) {
                System.out.println("Jenis kendaraan tidak valid!");
                System.out.println("Program selesai.");
                input.close();
                return;
            }
            
            // Pilihan strategy
            System.out.println("\nPilih jenis proses sewa:");
            System.out.println("1. Sewa Harian");
            System.out.println("2. Sewa Mingguan");
            System.out.println("3. Sewa Bulanan");
            System.out.print("Masukkan pilihan: ");
            pilihanProses = input.nextInt();
            
            // Input lama sewa
            System.out.print("Masukkan lama sewa (dalam hari): ");
            lamaSewa = input.nextInt();
            
            // Menentukan strategy
            // Bagian ini tetap sederhana dan tidak if-else panjang
            PerhitunganSewaStrategy strategy = null;
            
            switch (pilihanProses) {
                case 1:
                    strategy = new SewaHarianStrategy();
                    break;
                case 2:
                    strategy = new SewaMingguanStrategy();
                    break;
                case 3:
                    strategy = new SewaBulananStrategy();
                    break;
                default:
                    System.out.println("Pilihan proses tidak valid!");
                    System.out.println("Program selesai.");
                    input.close();
                    return;
            }
            
            // Membuat object service untuk memproses rental
            RentalService rentalService = new RentalService(kendaraan, strategy, lamaSewa);
            
            // Menampilkan hasil
            rentalService.tampilkanHasil();
        }
    }
}