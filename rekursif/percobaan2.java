package jobsheet13.rekursif;

import java.util.Scanner;

public class percobaan2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Bilangan yang dihitung: ");
        int Bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        int Pangkat = sc.nextInt();
        int hasil = hitungPangkat(Bilangan, Pangkat);
        System.out.print("1 = " + hasil);
    }

    static int hitungPangkat(int x, int y){
        if (y == 0) {
            return (1);
        } else {
            System.out.print(x + "x");
            return (x * hitungPangkat(x, y - 1));
        }
    }
}