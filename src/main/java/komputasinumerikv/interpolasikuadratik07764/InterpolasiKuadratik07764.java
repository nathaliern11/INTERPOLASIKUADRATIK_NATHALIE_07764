/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package komputasinumerikv.interpolasikuadratik07764;

/**
 *
 * @author rcmot
 */
import java.util.Scanner;
import java.text.DecimalFormat;

public class InterpolasiKuadratik07764 {
    
    // Method untuk menghitung koefisien a, b, c
    public static double[] hitungKoefisien(double x0, double y0, double x1, double y1, double x2, double y2) {
        double[] koefisien = new double[3];
        
        // Hitung koefisien a
        koefisien[0] = (y0 / ((x0 - x1) * (x0 - x2))) 
                     + (y1 / ((x1 - x0) * (x1 - x2))) 
                     + (y2 / ((x2 - x0) * (x2 - x1)));
        
        // Hitung koefisien b
        koefisien[1] = (y0 * (x1 + x2) / ((x0 - x1) * (x0 - x2))) 
                     + (y1 * (x0 + x2) / ((x1 - x0) * (x1 - x2))) 
                     + (y2 * (x0 + x1) / ((x2 - x0) * (x2 - x1)));
        
        // Hitung koefisien c
        koefisien[2] = (y0 * x1 * x2 / ((x0 - x1) * (x0 - x2))) 
                     + (y1 * x0 * x2 / ((x1 - x0) * (x1 - x2))) 
                     + (y2 * x0 * x1 / ((x2 - x0) * (x2 - x1)));
        
        return koefisien;
    }
    
    // Method untuk menghitung nilai y pada x tertentu
    public static double hitungInterpolasi(double a, double b, double c, double x) {
        return (a * Math.pow(x, 2)) + (b * x) + c;
    }
    
    // Method untuk menampilkan header
    public static void tampilkanHeader() {
        System.out.println("==============================================");
        System.out.println("       PROGRAM INTERPOLASI KUADRATIK");
        System.out.println("       NPM: 06.2024.1.07764");
        System.out.println("       Nama: Nathalie R Nadeak");
        System.out.println("==============================================");
        System.out.println();
    }
    
    // Method untuk menampilkan hasil
    public static void tampilkanHasil(double x0, double y0, double x1, double y1, 
                                      double x2, double y2, double xTarget, 
                                      double a, double b, double c, double hasil) {
        DecimalFormat df = new DecimalFormat("0.0000");
        
        System.out.println("\n==============================================");
        System.out.println("                HASIL PERHITUNGAN");
        System.out.println("==============================================");
        System.out.println("Titik data yang digunakan:");
        System.out.printf("(x0, y0) = (%.2f, %.2f)\n", x0, y0);
        System.out.printf("(x1, y1) = (%.2f, %.2f)\n", x1, y1);
        System.out.printf("(x2, y2) = (%.2f, %.2f)\n", x2, y2);
        System.out.println("----------------------------------------------");
        System.out.println("Koefisien persamaan kuadrat:");
        System.out.println("a = " + df.format(a));
        System.out.println("b = " + df.format(b));
        System.out.println("c = " + df.format(c));
        System.out.println("----------------------------------------------");
        System.out.println("Persamaan kuadrat yang dihasilkan:");
        System.out.println("y(x) = " + df.format(a) + "x² + " + df.format(b) + "x + " + df.format(c));
        System.out.println("----------------------------------------------");
        System.out.println("Hasil interpolasi pada x = " + xTarget);
        System.out.printf("y(%.2f) = %.4f\n", xTarget, hasil);
        System.out.println("==============================================");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Tampilkan header
        tampilkanHeader();
        
        try {
            // Input 3 titik data
            System.out.println("MASUKKAN 3 TITIK DATA (x,y):");
            System.out.print("Titik 1 (x0, y0): ");
            double x0 = scanner.nextDouble();
            double y0 = scanner.nextDouble();
            
            System.out.print("Titik 2 (x1, y1): ");
            double x1 = scanner.nextDouble();
            double y1 = scanner.nextDouble();
            
            System.out.print("Titik 3 (x2, y2): ");
            double x2 = scanner.nextDouble();
            double y2 = scanner.nextDouble();
            
            // Input nilai x yang ingin diinterpolasi
            System.out.print("\nMasukkan nilai x yang ingin diinterpolasi: ");
            double xTarget = scanner.nextDouble();
            
            // Validasi input
            if (x0 == x1 || x0 == x2 || x1 == x2) {
                System.out.println("ERROR: Nilai x harus berbeda untuk setiap titik!");
                return;
            }
            
            // Hitung koefisien
            double[] koefisien = hitungKoefisien(x0, y0, x1, y1, x2, y2);
            double a = koefisien[0];
            double b = koefisien[1];
            double c = koefisien[2];
            
            // Hitung hasil interpolasi
            double hasil = hitungInterpolasi(a, b, c, xTarget);
            
            // Tampilkan hasil
            tampilkanHasil(x0, y0, x1, y1, x2, y2, xTarget, a, b, c, hasil);
            
        } catch (Exception e) {
            System.out.println("ERROR: Input tidak valid! Pastikan memasukkan angka.");
        } finally {
            scanner.close();
        }
    }
}