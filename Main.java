import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Hewan> daftarHewan = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n<=== Aplikasi Manajemen Hewan Peliharaan ===>");
            System.out.println("1. Tambah Data Hewan");
            System.out.println("2. Lihat Daftar Hewan");
            System.out.println("3. Pilih Hewan untuk Aksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch (pilihan) {
                case 1 -> tambahHewan();
                case 2 -> tampilkanHewan();
                case 3 -> aksiHewan();
                case 0 -> System.out.println("Trimakasieh <3");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }
    public static void tambahHewan() {
        System.out.println("Pilih jenis hewan:");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.println("3. Burung");
        int jenis = sc.nextInt();
        sc.nextLine();

        System.out.print("Masukkan nama hewan: ");
        String nama = sc.nextLine();

        switch (jenis) {
            case 1 -> daftarHewan.add(new Kucing(nama));
            case 2 -> daftarHewan.add(new Anjing(nama));
            case 3 -> daftarHewan.add(new Burung(nama));
            default -> System.out.println("Jenis tidak valid!");
        }
    }
    public static void tampilkanHewan() {
    if (daftarHewan.isEmpty()) {
        System.out.println("Belum ada data hewan.");
    } else {
        System.out.println("<=== Daftar Hewan ===>");
        for (int i = 0; i < daftarHewan.size(); i++) {
            Hewan h = daftarHewan.get(i);
            System.out.println((i+1)+". " + h.nama + " (" + h.jenis + ")");
        }
    }
}
    public static void aksiHewan() {
        if (daftarHewan.isEmpty()) {
            System.out.println("Belum ada data hewan.");
            return;
        }

        tampilkanHewan();
        System.out.print("Pilih nomor hewan: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx < 1 || idx > daftarHewan.size()) {
            System.out.println("Pilihan invalid!");
            return;
        }
        Hewan h = daftarHewan.get(idx - 1);
        System.out.println("Pilih aksi:");
        System.out.println("1. Makan");
        System.out.println("2. Tidur");
        System.out.println("3. Rolling");
        int aksi = sc.nextInt();

        switch (aksi) {
            case 1 -> h.makan();
            case 2 -> h.tidur();
            case 3 -> h.rolling();
            default -> System.out.println("Aksi invalid!");
        }
    }
}
