public class Lingkaran extends bidangDuaDimensi {
    private double r;

    Lingkaran(String nama, double r) {
        super(nama);
        this.r = r;
    }

    double luas() {
        return Math.PI * r * r;
    }

}
