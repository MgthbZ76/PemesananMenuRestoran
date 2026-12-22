package child;

public class Menu {
    private String kode;
    private String nama;
    private String kategori;
    private int harga;
    private boolean aktif = true;

    public Menu(String kode, String nama, String kategori, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getHarga() {
        return harga;
    }

    public boolean isAktif() {
        return aktif;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

    public String toString() {
        return kode + " | " + nama + " | " + kategori + " | Rp" + harga;
    }

}
