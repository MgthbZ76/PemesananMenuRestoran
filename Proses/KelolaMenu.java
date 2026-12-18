package Proses;

import Data.ItemPesanan;
import Data.Menu;
import StrukturData.MenuBST;
import StrukturData.RelasiPesanan;

import java.util.List;

public class KelolaMenu {
    private final MenuBST menu;
    private final RelasiPesanan relasi;

    public KelolaMenu(MenuBST menu, RelasiPesanan relasi) {
        this.menu = menu;
        this.relasi = relasi;
    }

    public boolean tambah(String kode, String nama, String kategori, int harga) {
        return harga > 0 && menu.sisip(new Menu(kode, nama, kategori, harga));
    }

    public List<Menu> daftar() {
        return menu.inorder();
    }

    public boolean setDiskon(String kode, int persen) {
        Menu m = menu.cari(kode);
        if (m == null || persen < 0 || persen > 100) return false;
        m.diskon = persen;
        return true;
    }

    public String hapus(String kode) {
        Menu m = menu.cari(kode);
        if (m == null) return "Menu tidak ditemukan.";
        for (ItemPesanan r = relasi.first; r != null; r = r.next) {
            if (r.menu == m && !r.pesanan.lunas) {
                return "Gagal: menu masih ada di pesanan yang belum dibayar.";
            }
        }
        menu.hapus(kode);
        return "Menu dihapus.";
    }
}