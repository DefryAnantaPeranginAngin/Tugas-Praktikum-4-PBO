package tugaspraktikum4;

/**
 *
 * @author Defry Ananta
 */

// Subclass Balok → Override method volume dan luas permukaan dari BangunRuang
public class Balok extends BangunRuang {
    double p, l, t;

    Balok(double p, double l, double t) {
        this.p = p;
        this.l = l;
        this.t = t;
    }

    @Override
    double volume() {
        return p * l * t;
    }

    @Override
    double luasPermukaan() {
        return 2 * (p*l + p*t + l*t);
    }
}