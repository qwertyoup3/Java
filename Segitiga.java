/**
 * Kelas Segitiga merepresentasikan bangun datar segitiga siku-siku.
 * Mewarisi (extends) kelas abstrak BangunDatar dan
 * mengimplementasikan method luas() dan keliling().
 *
 * Rumus:
 *   Luas     = 0.5 x alas x tinggi
 *   Sisi miring (hipotenusa) = √(alas² + tinggi²)
 *   Keliling = alas + tinggi + sisi miring
 *
 * @author Indri Wahyu Setyaningrum
 * @NIM E31251865
 */
public class Segitiga extends BangunDatar {

    /** Panjang alas segitiga */
    public double alas;

    /** Tinggi segitiga */
    public double tinggi;

    /**
     * Konstruktor untuk membuat objek Segitiga.
     * @param alas  panjang alas segitiga
     * @param tinggi tinggi segitiga
     */
    public Segitiga(double alas, double tinggi) {
        this.alas  = alas;
        this.tinggi = tinggi;
    }

    /**
     * Menghitung luas segitiga.
     * Luas = 0.5 * alas * tinggi
     * @return luas segitiga
     */
    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }

    /**
     * Menghitung keliling segitiga siku-siku.
     * Sisi miring dihitung menggunakan teorema Pythagoras:
     *   sisiMiring = √(alas² + tinggi²)
     * Keliling = alas + tinggi + sisiMiring
     * @return keliling segitiga
     */
    @Override
    public double keliling() {
        double sisiMiring = Math.sqrt(alas * alas + tinggi * tinggi);
        return alas + tinggi + sisiMiring;
    }
}
