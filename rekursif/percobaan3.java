package jobsheet13.rekursif;

import java.util.Scanner;

public class percobaan3 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Jumlah saldo awal: ");
        double saldoAwal = sc.nextDouble();
        System.out.println("Lamanya investasi (tahun): ");
        int tahun = sc.nextInt();

        System.out.printf("Jumlah Saldo setelah " + tahun + " tahun: ", hitungLaba(saldoAwal, tahun));
    }
    
    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }
}
