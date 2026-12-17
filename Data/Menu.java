package Data;

public class Menu {
    public String kode, nama, kategori;
    public int harga;
    public int diskon;
    public Menu left, right;

    public Menu(String kode, String nama, String kategori, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }

    public int hargaJual() {
        return harga - harga * diskon / 100;
    }
}