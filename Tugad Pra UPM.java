import java.util.Scanner;

public class ProgramMahasiswa {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Header Program
        System.out.println("******PROGRAM MAHASISWA******");
        System.out.println("=============================");
        System.out.println("NPM   = 202443500303");
        System.out.println("Nama  = Aulan Nur Faiz");
        System.out.println("Menghitung = luas lingkaran");
        System.out.println("=============================");

        // Input jumlah data
        System.out.print("Masukkan Banyak Data = ");
        int jumlah = input.nextInt();

        // Deklarasi array
        double[] alas = new double[jumlah];
        double[] tinggi = new double[jumlah];
        double[] luas = new double[jumlah];
        double totalLuas = 0;

        // Input data
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\nData ke = " + (i + 1));
            System.out.print("Alas    = ");
            alas[i] = input.nextDouble();
            System.out.print("Tinggi  = ");
            tinggi[i] = input.nextDouble();
            luas[i] = 0.5 * alas[i] * tinggi[i];
            totalLuas += luas[i];
        }

        // Tabel Output
        System.out.println("\n================================================");
        System.out.println("| No | Alas     | Tinggi  | Luas               |");
        System.out.println("================================================");

        for (int i = 0; i < jumlah; i++) {
            System.out.printf("| %-2d | %-8.2f | %-7.2f | %-18.2f |\n", (i + 1), alas[i], tinggi[i], luas[i]);
        }

        System.out.println("================================================");
        System.out.printf("Total Luas = %.2f\n", totalLuas);

        input.close();
    }
