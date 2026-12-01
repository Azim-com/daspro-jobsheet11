public class PengunjungCafe01 {

static void daftarPengunjung(String... namaPengunjung) {
    System.out.println("Daftar nama pengunjung: ");
    for (String nama : namaPengunjung) {
        System.out.println("- " + nama);
    }
}

static int hitungTotalBelanja(int... harga) {
    int total = 0;

    for (int nilai : harga) {
        total += nilai;
    }

    return total;
}

public static void main(String[] args) {
    String[] pengunjung = {"Ali", "Budi", "Citra"};
    daftarPengunjung(pengunjung);

    System.out.println("1 Argumen: " + hitungTotalBelanja(1000));
    System.out.println("3 Argumen: " + hitungTotalBelanja(10000, 15000, 20000));
    System.out.println("5 Argumen: " + hitungTotalBelanja(10000, 15000, 20000, 5000, 10000));
}
}