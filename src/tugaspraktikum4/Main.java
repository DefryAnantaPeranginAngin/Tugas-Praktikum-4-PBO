package tugaspraktikum4;

/**
 *
 * @author Defry Ananta
 */

// Main Program
public class Main {
    public static void main(String[] args) {
        // --- Overriding ---
        BangunRuang kubus = new Kubus(5);
        BangunRuang balok = new Balok(4, 3, 2);

        System.out.println("=== Overriding ===");
        System.out.println("Volume Kubus        : " + kubus.volume());
        System.out.println("Luas Permukaan Kubus: " + kubus.luasPermukaan());

        System.out.println("Volume Balok        : " + balok.volume());
        System.out.println("Luas Permukaan Balok: " + balok.luasPermukaan());

        // --- Overloading ---
        BangunRuang br = new BangunRuang();
        System.out.println("\n=== Overloading ===");
        br.operasi(5);          // untuk kubus
        br.operasi(4, 3, 2);    // untuk balok
    }
}