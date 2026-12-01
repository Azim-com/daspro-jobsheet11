import java.util.Scanner;
public class Kafe01 {

public static void menu(String namaPelanggan, boolean isMember) {
    System.out.println("Selamat datang, " + namaPelanggan + "!");

    if (isMember) {
        System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
    }

    System.out.println("===== MENU RESTO KAFE =====");
    System.out.println("1. Kopi Hitam - Rp. 15.000");
    System.out.println("2. Cappuccino - Rp. 20.000");
    System.out.println("3. Latte - Rp. 22.000");
    System.out.println("4. Teh Tarik - Rp. 12.000");
    System.out.println("5. Roti Bakar - Rp. 10.000");
    System.out.println("6. Mie Goreng - Rp. 18.000");
    System.out.println("===========================");
    System.out.println("Silahkan pilih menu yang Anda inginkan.");
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    menu("Azim", true);
    System.out.print("Masukkan kode promo (NO jika tidak ada): ");
    String kodePromo = sc.nextLine();

    int total = 0;

    while (true) {
        System.out.print("Masukkan nomor menu (0 untuk selesai): ");
        int pilihanMenu = sc.nextInt();

        if (pilihanMenu == 0) {
            break;
        }

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }

        System.out.print("Masukkan jumlah pesanan anda: ");
        int jumlah = sc.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah tidak valid");
            continue;
        }

        total += hitungTotalHarga01(pilihanMenu, jumlah);
    }
    int diskon = hitungDiskon(total, kodePromo, true);
    System.out.println("Total Keseluruhan adalah : Rp. " + (total - diskon));
}

public static int hitungTotalHarga01(int pilihanMenu, int banyakItem) {
    int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    if (pilihanMenu < 1 || pilihanMenu > 6) {
        return -1;
    }

    return hargaItems[pilihanMenu - 1] * banyakItem;
}

public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
    int persenDiskon = 0;

    if (kodePromo.equals("DISKON50")) {
        persenDiskon = 50;
    } else if (kodePromo.equals("DISKON30")) {
        persenDiskon = 30;
    } else {
        System.out.println("Kode promo invalid");
    }

    if (isMember) {
        persenDiskon += 10;
    }

    return total * persenDiskon / 100;
}
}