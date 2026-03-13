/**
 * Kelas Persegi merepresentasikan bangun datar persegi.
 * Mewarisi (extends) kelas abstrak BangunDatar dan
 * mengimplementasikan method luas() dan keliling().
 *
 * Rumus:
 *   Luas    = sisi x sisi
 *   Keliling = 4 x sisi
 *
 * @author Indri Wahyu Setyaningrum
 * @NIM E31251865
 */
public class Persegi extends BangunDatar {

    /** Panjang sisi persegi */
    public double sisi;

    /**
     * Konstruktor untuk membuat objek Persegi.
     * @param sisi panjang sisi persegi
     */
    public Persegi(double sisi) {
        this.sisi = sisi;
    }

    /**
     * Menghitung luas persegi.
     * Luas = sisi * sisi
     * @return luas persegi
     */
    @Override
    public double luas() {
        return sisi * sisi;
    }

    /**
     * Menghitung keliling persegi.
     * Keliling = 4 * sisi
     * @return keliling persegi
     */
    @Override
    public double keliling() {
        return 4 * sisi;
    }
}
