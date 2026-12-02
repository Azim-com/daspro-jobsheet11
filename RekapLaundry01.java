import java.util.Scanner;
public class RekapLaundry01 {
    static Scanner sc = new Scanner(System.in);

    static String[] layanan;
    static int[] harga;
    static int[][] data;
    static int jumlahLayanan;
    static int jumlahHari;

    static void inputData() {
        System.out.print("Masukkan jumlah layanan: ");
        jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        jumlahHari = sc.nextInt();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah harus lebih dari 0!");
            return;
        }
        layanan = new String[jumlahLayanan];
        harga = new int[jumlahLayanan];
        data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            sc.nextLine();
            System.out.println("\nLayanan ke-" + (i + 1));
            System.out.print("Nama layanan: ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg: ");
            harga[i] = sc.nextInt();

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData() {
        System.out.println("\n===== REKAP DATA LAUNDRY =====");
        System.out.printf("%-18s", "Layanan");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.printf("%-18s", layanan[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-12d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < jumlahHari; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTerbanyak() {
        int terbesar = 0;
        for (int i = 1; i < jumlahLayanan; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, terbesar)) {
                terbesar = i;
            }
        }
        System.out.println("\n===== LAYANAN TERBANYAK =====");
        System.out.println("Layanan: " + layanan[terbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, terbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int terbesar = 0;
        for (int j = 0; j < jumlahHari; j++) {
            int total = 0;
            for (int i = 0; i < jumlahLayanan; i++) {
                total += data[i][j];
            }
            if (total > terbesar) {
                terbesar = total;
                indeksHari = j;
            }
        }
        return indeksHari;
    }

    static void hitungPendapatan() {
        double totalPendapatan = 0;
        System.out.println("\n===== PENDAPATAN LAUNDRY =====");
        for (int i = 0; i < jumlahLayanan; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + " : Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        inputData();
        if (data == null) {
            sc.close();
            return;
        }
        tampilData();

        System.out.println("\n===== TOTAL BERAT LAYANAN =====");
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak();
        int indeks = hariTersibuk(data);

        System.out.println("\n===== HARI TERSIBUK =====");
        System.out.println("Hari ke-" + (indeks + 1));
        hitungPendapatan();
        sc.close();
    }
}