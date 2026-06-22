import java.util.Scanner;
import java.util.ArrayList;


class Mahasiswa {
    String nim, nama, prodi;

    public Mahasiswa(String nim, String nama, String prodi) {
        this.nim = nim;
        this.nama = nama;
        this.prodi = prodi;
    }
}

public class Uasno4 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            ArrayList<Mahasiswa> dataMahasiswa = new ArrayList<>();
            boolean isRunning = true;
            
            while (isRunning) {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Input Data Mahasiswa");
                System.out.println("2. Tampilkan Data Mahasiswa");
                System.out.println("3. Cari Data Mahasiswa Berdasarkan NIM");
                System.out.println("4. Keluar");
                System.out.print("Pilih menu (1-4): ");
                
                String pilihan = input.nextLine();
                
                switch (pilihan) {
                    case "1" -> {
                        System.out.print("Masukkan NIM: ");
                        String nim = input.nextLine();
                        System.out.print("Masukkan Nama: ");
                        String nama = input.nextLine();
                        System.out.print("Masukkan Program Studi: ");
                        String prodi = input.nextLine();
                        
                        dataMahasiswa.add(new Mahasiswa(nim, nama, prodi));
                        System.out.println("Data berhasil ditambahkan!");
                    }
                        
                    case "2" -> {
                        if (dataMahasiswa.isEmpty()) {
                            System.out.println("Data mahasiswa masih kosong.");
                        } else {
                            System.out.println("\n--- Data Mahasiswa ---");
                            for (int i = 0; i < dataMahasiswa.size(); i++) {
                                Mahasiswa mhs = dataMahasiswa.get(i);
                                System.out.println((i + 1) + ". NIM: " + mhs.nim + ", Nama: " + mhs.nama + ", Prodi: " + mhs.prodi);
                            }
                        }
                    }
                        
                    case "3" -> {
                        System.out.print("Masukkan NIM yang dicari: ");
                        String cariNim = input.nextLine();
                        boolean ditemukan = false;
                        
                        for (Mahasiswa mhs : dataMahasiswa) {
                            if (mhs.nim.equals(cariNim)) {
                                System.out.println("\n--- Data Ditemukan ---");
                                System.out.println("NIM   : " + mhs.nim);
                                System.out.println("Nama  : " + mhs.nama);
                                System.out.println("Prodi : " + mhs.prodi);
                                ditemukan = true;
                                break;
                            }
                        }
                        if (!ditemukan) {
                            System.out.println("Data tidak ditemukan.");
                        }
                    }
                        
                    case "4" -> {
                        System.out.println("Keluar dari program. Terima kasih!");
                        isRunning = false;
                    }
                        
                    default -> System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                }
            }
        }
    }
}