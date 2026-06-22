import java.util.Scanner;

public class Uasno05 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Nama Pelanggan: ");
            String nama = input.nextLine();
            
            System.out.println("Tipe Kamar yang tersedia: Standard, Deluxe, Suite");
            System.out.print("Pilih Tipe Kamar: ");
            String tipeKamar = input.nextLine().toLowerCase();
            
            System.out.print("Lama Menginap (malam): ");
            int lamaMenginap = input.nextInt();
            
            double hargaPerMalam = 0;
            switch (tipeKamar) {
                case "standard":
                    hargaPerMalam = 300000;
                    break;
                case "deluxe":
                    hargaPerMalam = 500000;
                    break;
                case "suite":
                    hargaPerMalam = 800000;
                    break;
                default:
                    System.out.println("Tipe kamar tidak valid.");
                    input.close();
                    return; 
            }
            
           
            double totalBiaya = hargaPerMalam * lamaMenginap;
            double diskon = 0;
            
            
            if (lamaMenginap > 5) {
                diskon = 0.20 * totalBiaya;
            } else if (lamaMenginap >= 3 && lamaMenginap <= 5) {
                diskon = 0.10 * totalBiaya;
            }
            
            double totalBayar = totalBiaya - diskon;
            
            
            String printTipe = tipeKamar.substring(0, 1).toUpperCase() + tipeKamar.substring(1);
          
            System.out.println("\n===== STRUK RESERVASI =====");
            System.out.println("Nama Pelanggan  : " + nama);
            System.out.println("Tipe Kamar      : " + printTipe);
            System.out.println("Lama Menginap   : " + lamaMenginap + " malam");
            System.out.printf("Total Biaya     : Rp %,.0f\n", totalBiaya);
            System.out.printf("Diskon          : Rp %,.0f\n", diskon);
            System.out.printf("Total Bayar     : Rp %,.0f\n", totalBayar);
        }
    }
}