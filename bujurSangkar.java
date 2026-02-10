public class bujurSangkar extends bidangDuaDimensi {
    private int sisi;

    bujurSangkar(String nama, int sisi) {
        super(nama);
        this.sisi = sisi;
    }

    double luas() {
        return sisi * sisi;
    }
}
