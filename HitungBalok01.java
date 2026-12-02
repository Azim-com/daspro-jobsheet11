public class HitungBalok01 {
    static int hitungLuas(int p, int l) {
        return p * l;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        System.out.println(hitungLuasPermukaanBalok(4, 3, 5));
        System.out.println(hitungLuasPermukaanBalok(6, 4, 3));
        System.out.println(hitungLuasPermukaanBalok(5, 5, 2));
    }
}