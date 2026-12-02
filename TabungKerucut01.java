import java.util.Scanner;
public class TabungKerucut01 {
    static double luasLingkaran(double r) {
        return 3.14 * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * 3.14 * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Volume Tabung");
            System.out.println("2. Luas Permukaan Tabung");
            System.out.println("3. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                System.out.print("Masukkan jari-jari: ");
                double r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = sc.nextDouble();

                if (r <= 0 || t <= 0) {
                    System.out.println(
                        "Jari-jari dan tinggi harus lebih dari 0!"
                    );
                    continue;
                }

                switch (pilihan) {
                    case 1:
                        System.out.println(
                            "Volume Tabung = " +
                            volumeTabung(r, t)
                        );
                        break;
                    case 2:
                        System.out.println(
                            "Luas Permukaan Tabung = " +
                            luasPermukaanTabung(r, t)
                        );
                        break;
                    case 3:
                        System.out.println(
                            "Volume Kerucut = " +
                            volumeKerucut(r, t)
                        );
                        break;
                }
            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }
        } while (pilihan != 0);
        System.out.println("Program selesai.");
        sc.close();
    }
}