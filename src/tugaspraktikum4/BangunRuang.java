package tugaspraktikum4;

/**
 *
 * @author Defry Ananta
 */

// superclass
public class BangunRuang {
    double volume() {
        return 0;
    }

    double luasPermukaan() {
        return 0;
    }

    // Overloading (Menggunakan nama method yang sama dengan parameter yang berbeda sesuai kebutuhan)
    // Hitung volume & luas untuk balok
    void operasi(double p, double l, double t) {
        double volume = p * l * t;
        double luas = 2 * (p*l + p*t + l*t);
        System.out.println("Volume Balok        : " + volume);
        System.out.println("Luas Permukaan Balok: " + luas);
    }

    // Hitung volume & luas untuk kubus
    void operasi(double sisi) {
        double volume = sisi * sisi * sisi;
        double luas = 6 * sisi * sisi;
        System.out.println("Volume Kubus        : " + volume);
        System.out.println("Luas Permukaan Kubus: " + luas);
    }
}