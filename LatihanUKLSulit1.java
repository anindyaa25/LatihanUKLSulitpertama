/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.latihanuklsulit1;

import java.util.Scanner;

/**
 *
 * @author Nabila Anindya
 */
public class LatihanUKLSulit1 {
  static double hitungRataRata(double[] nilai, int jumlahSiswa) {
        double total = 0;
        for (int i = 0; i < jumlahSiswa; i++) {
            total += nilai[i];
        }
        return total / jumlahSiswa;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = input.nextInt();

        double[] nilai = new double[jumlahSiswa];

        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + (i+1) + ": ");
            nilai[i] = input.nextDouble();
        }

        double hasil = hitungRataRata(nilai, jumlahSiswa);
        System.out.println("Rata-rata nilai siswa = " + hasil);
    }
}

    


