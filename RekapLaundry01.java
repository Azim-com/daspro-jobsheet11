public class RekapLaundry01 {
    static String[] layanan = {"Cuci Kering","Cuci Setrika","Setrika Saja","Express"};
    static String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    static int[] harga = {6000, 8000, 5000, 12000};
    static int[][] data = new int[4][6];

    static void inputData() {
        int[][] dataAwal = {{12, 15, 10, 18, 20, 25}, {20, 18, 22, 15, 30, 35}, {8, 5, 10, 7, 6, 12}, {3, 6, 2, 5, 8, 10}};

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = dataAwal[i][j];
            }
        }
    }

    static void tampilData() {
        System.out.println("\n===== REKAP DATA LAUNDRY =====");
        System.out.printf("%-17s", "Layanan");

        for (String h : hari) {
            System.out.printf("%-9s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-17s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-9d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTerbanyak() {
        int indeksTerbesar = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {
                indeksTerbesar = i;
            }
        }
        System.out.println("\n===== LAYANAN TERBANYAK =====");
        System.out.println("Nama layanan: " + layanan[indeksTerbesar]);
        System.out.println("Total berat: " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }
        return indeksHari;
    }

    static void hitungPendapatan() {
        double totalPendapatan = 0;
        System.out.println("\n===== PENDAPATAN LAUNDRY =====");
        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            double pendapatan = totalBerat * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + " : Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        inputData();
        tampilData();
        System.out.println("\n===== TOTAL BERAT PER LAYANAN =====");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTerbanyak();
        int indeksHari = hariTersibuk(data);
        System.out.println("\n===== HARI TERSIBUK =====");
        System.out.println(hari[indeksHari]);
        hitungPendapatan();
    }
}