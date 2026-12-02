import java.util.Scanner;
public class RekapLaundry01 {
    static String[] layanan = {"Cuci Kering","Cuci Setrika","Setrika Saja","Express"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static String[] hari = {"Senin", "Selasa", "Rabu","Kamis", "Jumat", "Sabtu"};

    static void inputData(Scanner input, int[][] data) {
        System.out.println("=== INPUT DATA BERAT CUCIAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nLayanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat hari " + hari[j] + " (kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }

    static void tampilData(int[][] data) {
        System.out.println("\n=== REKAP DATA LAUNDRY ===");
        System.out.printf("%-18s", "Layanan");
        for (String namaHari : hari) {
            System.out.printf("%-9s", namaHari);
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s", layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-9d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < hari.length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTerbanyak(int[][] data) {
        int indeksTerbesar = 0;
        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i) >
                totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }
        System.out.println("\n=== LAYANAN TERBANYAK ===");
        System.out.println("Nama layanan: " + layanan[indeksTerbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeksTerbesar = 0;
        int totalTerbesar = 0;
        for (int i = 0; i < hari.length; i++) {
            int totalHari = 0;
            for (int j = 0; j < layanan.length; j++) {
                totalHari += data[j][i];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksTerbesar = i;
            }
        }
        return indeksTerbesar;
    }

    static void hitungPendapatan(int[][] data) {
        int totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN LAUNDRY ===");
        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-18s: Rp%,d%n", layanan[i], pendapatan);
        }
        System.out.printf("Total pendapatan: Rp%,d%n", totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] data = new int[4][6];

        inputData(input, data);
        tampilData(data);
        layananTerbanyak(data);

        int indeksHari = hariTersibuk(data);
        System.out.println("\n=== HARI TERSIBUK ===");
        System.out.println("Hari: " + hari[indeksHari]);
        hitungPendapatan(data);

        input.close();
    }
}