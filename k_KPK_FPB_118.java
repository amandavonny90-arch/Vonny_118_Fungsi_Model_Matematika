package vonny_118_fungsi_matematika_bp;
import java.util.Scanner;
public class k_KPK_FPB_118 {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
       
     int pilihan;

        do {
            System.out.println("\n=== HITUNG FPB dan KPK ===");
            System.out.println("1. Hitung FPB & KPK");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                // 1. Input dua angka
                System.out.print("Masukkan angka pertama: ");
                int angka1 = input.nextInt();

                System.out.print("Masukkan angka kedua: ");
                int angka2 = input.nextInt();

                // 2. Panggil fungsi perhitungan
                int fpb = hitungFPB(angka1, angka2);
                int kpk = hitungKPK(angka1, angka2, fpb);

                // 3. Tampilkan hasil
                System.out.println("----------------------------------");
                System.out.println("FPB dari " + angka1 + " dan " + angka2 + " adalah: " + fpb);
                System.out.println("KPK dari " + angka1 + " dan " + angka2 + " adalah: " + kpk);
                System.out.println("----------------------------------");
            }

        } while (pilihan != 2);

        System.out.println("Program selesai. Terima kasih!");
    }

    // --- Fungsi Menghitung FPB (Euclidean) ---
    public static int hitungFPB(int a, int b) {
        if (a < 0) a = -a;
        if (b < 0) b = -b;

        while (b != 0) {
            int sisaBagi = a % b;
            a = b;
            b = sisaBagi;
        }
        return a;
    }

    // --- Fungsi Menghitung KPK ---
    public static int hitungKPK(int a, int b, int fpb) {
        if (a == 0 || b == 0) return 0;

        long hasilKali = (long) a * b;
        return (int) (hasilKali / fpb);
    }
}
