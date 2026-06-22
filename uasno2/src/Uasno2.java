import java.util.Scanner;

public class Uasno2 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Nama Barang: ");
            String namaBarang = input.nextLine();
            
            System.out.print("Harga Barang: ");
            double harga = input.nextDouble();
            
            System.out.print("Jumlah Beli: ");
            int jumlah = input.nextInt();
            
            double totalBelanja = harga * jumlah;
            double diskon = 0;
            
            if (totalBelanja >= 500000) {
                diskon = 0.15 * totalBelanja;
            } else if (totalBelanja >= 250000) {
                diskon = 0.10 * totalBelanja;
            }
            
            double totalBayar = totalBelanja - diskon;
            
            System.out.println("\n=== STRUK PEMBELIAN ===");
            System.out.println("Nama Barang     : " + namaBarang);
            System.out.printf("Harga Barang    : Rp%,.0f\n", harga);
            System.out.println("Jumlah Beli     : " + jumlah);
            System.out.printf("Total Belanja   : Rp%,.0f\n", totalBelanja);
            System.out.printf("Potongan Diskon : Rp%,.0f\n", diskon);
            System.out.printf("Total Bayar     : Rp%,.0f\n", totalBayar);
        }
    }
}