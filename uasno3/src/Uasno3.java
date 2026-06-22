import java.util.Scanner;

public class Uasno3 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            double[] nilai = new double[10];
            double total = 0;
            System.out.println("Masukkan 10 nilai mahasiswa:");
            for (int i = 0; i < 10; i++) {
                System.out.print("Nilai ke-" + (i + 1) + ": ");
                nilai[i] = input.nextDouble();
                total += nilai[i];
            }
            
            double tertinggi = nilai[0];
            double terendah = nilai[0];
            
            for (int i = 1; i < 10; i++) {
                if (nilai[i] > tertinggi) tertinggi = nilai[i];
                if (nilai[i] < terendah) terendah = nilai[i];
            }
            
            double rataRata = total / 10;
            System.out.println("\nNilai Tertinggi : " + tertinggi);
            System.out.println("Nilai Terendah  : " + terendah);
            System.out.println("Rata-rata       : " + rataRata);
            System.out.println("Nilai di atas rata-rata:");
            
            for (int i = 0; i < 10; i++) {
                if (nilai[i] > rataRata) {
                    System.out.println(nilai[i]);
                }
            }
        }
    }
}