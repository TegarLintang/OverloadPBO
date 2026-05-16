import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BangunDatar bangun;

        System.out.print("Masukkan Panjang: ");
        double p = input.nextDouble();
        System.out.print("Masukkan Lebar: ");
        double l = input.nextDouble();
        
        bangun = new PersegiPanjang(p, l);
        System.out.println("Luas Persegi panjang adalah " + bangun.hitungLuas());
        System.out.println();

        // 2. Hitung Segitiga Siku-siku
        System.out.print("Masukkan Panjang (Alas): ");
        double alas = input.nextDouble();
        System.out.print("Masukkan Tinggi: ");
        double tinggi = input.nextDouble();
        
        bangun = new Segitiga(alas, tinggi);
        System.out.println("Luas Segitiga siku-siku adalah " + bangun.hitungLuas());
        System.out.println();

        System.out.print("Masukkan Jari-jari Lingkaran: ");
        double r = input.nextDouble();
        
        bangun = new Lingkaran(r);
        System.out.printf("Luas Lingkaran adalah %.2f\n", bangun.hitungLuas());

        input.close();
    }
}