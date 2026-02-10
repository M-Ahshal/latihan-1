public class App {
    public static void main(String[] args) {
        bujurSangkar bujursangkar = new bujurSangkar("Bujur Sangkar", 5);
        System.out.println("Nama: " + bujursangkar.getNama());
        System.out.println("Luas: " + bujursangkar.luas());
        System.out.println();
        Lingkaran lingkaran = new Lingkaran("Lingkaran", 7);
        System.out.println("Nama: " + lingkaran.getNama());
        System.out.println("Luas: " + lingkaran.luas());
    }
}
