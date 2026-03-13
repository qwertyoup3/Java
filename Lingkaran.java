/**
 * Kelas Lingkaran merepresentasikan bangun datar lingkaran.
 * Mewarisi (extends) kelas abstrak BangunDatar dan
 * mengimplementasikan method luas() dan keliling().
 *
 * Rumus:
 *   Luas     = π x r²
 *   Keliling = 2 x π x r
 *
 * @author Indri Wahyu Setyaningrum
 * @NIM E31251865
 */
public class Lingkaran extends BangunDatar {

    /** Jari-jari lingkaran */
    public double r;

    /**
     * Konstruktor untuk membuat objek Lingkaran.
     * @param r jari-jari lingkaran
     */
    public Lingkaran(double r) {
        this.r = r;
    }

    /**
     * Menghitung luas lingkaran.
     * Luas = π * r * r
     * @return luas lingkaran
     */
    @Override
    public double luas() {
        return Math.PI * r * r;
    }

    /**
     * Menghitung keliling (keliling) lingkaran.
     * Keliling = 2 * π * r
     * @return keliling lingkaran
     */
    @Override
    public double keliling() {
        return 2 * Math.PI * r;
    }
}
