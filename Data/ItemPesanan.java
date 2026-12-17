package Data;

public class ItemPesanan {
    public Pesanan pesanan;
    public Menu menu;
    public int porsi;
    public String catatan;
    public int harga;           
    public boolean lunas;       
    public ItemPesanan next;

    public ItemPesanan(Pesanan pesanan, Menu menu, int porsi, String catatan) {
        this.pesanan = pesanan;
        this.menu = menu;
        this.porsi = porsi;
        this.catatan = catatan;
        this.harga = menu.hargaJual();
    }

    public int subtotal() {
        return harga * porsi;
    }
}