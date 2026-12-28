package relasi;

import child.NodeMenu;
import parent.NodePesanan;

public class Relasi {
    private NodePesanan parent;
    private NodeMenu child;
    private int jumlahPorsi;
    private String catatan;
    private String namaMenuSaatPesan;
    private int hargaSaatPesan;

    public Relasi(NodePesanan parent, NodeMenu child, int jumlahPorsi, String namaMenuSaatPesan, int hargaSaatPesan, String catatan){
        this.parent = parent;
        this.child = child;
        this.jumlahPorsi = jumlahPorsi;
        this.namaMenuSaatPesan = namaMenuSaatPesan;
        this.hargaSaatPesan = hargaSaatPesan;

        if(catatan == null || catatan.isBlank()){
            this.catatan = "-";
        } else{
            this.catatan = catatan;
        }
    }

    public NodePesanan getParent() {
        return parent;
    }

    public NodeMenu getChild() {
        return child;
    }

    public int getJumlahPorsi() {
        return jumlahPorsi;
    }

    public String getCatatan() {
        return catatan;
    }

    public String getNamaMenuSaatPesan() {
        return namaMenuSaatPesan;
    }

    public int getHargaSaatPesan() {
        return hargaSaatPesan;
    }

    public void setParent(NodePesanan parent) {
        this.parent = parent;
    }

    public void setChild(NodeMenu child) {
        this.child = child;
    }

    public void setJumlahPorsi(int jumlahPorsi) {
        this.jumlahPorsi = jumlahPorsi;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public void setNamaMenuSaatPesan(String namaMenuSaatPesan) {
        this.namaMenuSaatPesan = namaMenuSaatPesan;
    }

    public void setHargaSaatPesan(int hargaSaatPesan) {
        this.hargaSaatPesan = hargaSaatPesan;
    }

    @Override
    public String toString(){
        return
        "- Nama Menu: " + namaMenuSaatPesan
        + " | Jumlah Porsi: " + jumlahPorsi
        + " | Harga: Rp" + hargaSaatPesan
        + " | Catatan: " + catatan;
    }
}
