package Data;

public class Pesanan {
    public int nomor;
    public int meja;
    public boolean lunas;
    public Pesanan next;

    public Pesanan(int nomor, int meja) {
        this.nomor = nomor;
        this.meja = meja;
    }
}