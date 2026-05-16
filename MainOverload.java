public class MainOverload {
    public static void main(String[] args) {
        System.out.println("Method main utama (String[] args) dijalankan.");
        
        main("Halo dari Overload String!");
        main(100, 200);
    }

    public static void main(String arg1) {
        System.out.println("Overloaded main (String): " + arg1);
    }

    public static void main(int x, int y) {
        System.out.println("Overloaded main (int, int): Hasil penjumlahan = " + (x + y));
    }
}