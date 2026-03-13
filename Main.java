/**
 * Kelas Main adalah titik masuk program (entry point).
 * Kelas ini bertugas membuat objek dari setiap subclass BangunDatar
 * dan menampilkan hasil perhitungan luas dan keliling masing-masing.
 *
 * Konsep OOP yang digunakan:
 *   - Inheritance   : Persegi, Lingkaran, Segitiga mewarisi BangunDatar
 *   - Polymorphism  : variabel bertipe BangunDatar dapat menampung objek subclass
 *   - Abstraction   : BangunDatar mendefinisikan kontrak tanpa implementasi
 *
 * @author Indri Wahyu Setyaningrum
 * @NIM E31251865
 */
public class Main {

    public static void main(String[] args) {

        // ---- Persegi dengan sisi = 5 ----
        // Polymorphism: objek Persegi disimpan dalam variabel BangunDatar
        BangunDatar persegi = new Persegi(5);
        System.out.println("=== Persegi ===");
        System.out.println("Sisi     : " + ((Persegi) persegi).sisi);
        System.out.printf ("Luas     : %.2f%n", persegi.luas());
        System.out.printf ("Keliling : %.2f%n", persegi.keliling());

        System.out.println();

        // ---- Lingkaran dengan jari-jari = 7 ----
        BangunDatar lingkaran = new Lingkaran(7);
        System.out.println("=== Lingkaran ===");
        System.out.println("Jari-jari : " + ((Lingkaran) lingkaran).r);
        System.out.printf ("Luas      : %.2f%n", lingkaran.luas());
        System.out.printf ("Keliling  : %.2f%n", lingkaran.keliling());

        System.out.println();

        // ---- Segitiga dengan alas = 6 dan tinggi = 8 ----
        BangunDatar segitiga = new Segitiga(6, 8);
        System.out.println("=== Segitiga ===");
        System.out.println("Alas     : " + ((Segitiga) segitiga).alas);
        System.out.println("Tinggi   : " + ((Segitiga) segitiga).tinggi);
        System.out.printf ("Luas     : %.2f%n", segitiga.luas());
        System.out.printf ("Keliling : %.2f%n", segitiga.keliling());
    }
}
