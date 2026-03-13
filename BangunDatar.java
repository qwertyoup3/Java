/**
 * Kelas abstrak BangunDatar
 * Merupakan superclass (parent class) dari semua bangun datar.
 * Mendefinisikan kontrak method luas() dan keliling() yang wajib
 * diimplementasikan oleh setiap subclass.
 *
 * @author Indri Wahyu Setyaningrum
 * @NIM E31251865
 */
public abstract class BangunDatar {

    /**
     * Menghitung luas bangun datar.
     * @return luas dalam satuan persegi
     */
    public abstract double luas();

    /**
     * Menghitung keliling bangun datar.
     * @return keliling dalam satuan panjang
     */
    public abstract double keliling();
}
