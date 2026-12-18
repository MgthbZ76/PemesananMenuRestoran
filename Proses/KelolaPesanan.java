package Proses;

import Data.ItemPesanan;
import Data.Menu;
import Data.Pesanan;
import StrukturData.DaftarPesanan;
import StrukturData.MenuBST;
import StrukturData.RelasiPesanan;

public class KelolaPesanan {
    private final DaftarPesanan pesanan;
    private final MenuBST menu;
    private final RelasiPesanan relasi;

    public KelolaPesanan(DaftarPesanan pesanan, MenuBST menu, RelasiPesanan relasi) {
        this.pesanan = pesanan;
        this.menu = menu;
        this.relasi = relasi;
    }

    public boolean buat(int nomor, int meja) {
        return nomor > 0 && meja > 0 && pesanan.sisip(new Pesanan(nomor, meja));
    }

    public Pesanan pertama() {
        return pesanan.first;
    }

    public boolean tambahItem(int nomor, String kode, int porsi, String catatan) {
        Pesanan p = pesanan.cari(nomor);
        Menu m = menu.cari(kode);
        if (p == null || m == null || p.lunas || porsi <= 0) return false;
        ItemPesanan r = relasi.cari(p, m);
        if (r != null && r.harga == m.hargaJual() && r.catatan.equals(catatan)) r.porsi += porsi;
        else relasi.sisip(new ItemPesanan(p, m, porsi, catatan));
        return true;
    }

    public boolean ubahPorsi(int nomor, String kode, int porsi) {
        Pesanan p = pesanan.cari(nomor);
        Menu m = menu.cari(kode);
        if (p == null || m == null || porsi < 0) return false;
        ItemPesanan r = relasi.cari(p, m);
        if (r == null) return false;
        if (porsi == 0) {
            relasi.hapus(r);
            perbaruiStatus(p);
        } else {
            r.porsi = porsi;
        }
        return true;
    }

    public int bayar(int nomor, String kode) {
        Pesanan p = pesanan.cari(nomor);
        if (p == null) return 0;
        int total = 0;
        for (ItemPesanan r = relasi.first; r != null; r = r.next) {
            if (r.pesanan == p && !r.lunas && (kode.isEmpty() || r.menu.kode.equalsIgnoreCase(kode))) {
                r.lunas = true;
                total += r.subtotal();
            }
        }
        if (total > 0) perbaruiStatus(p);
        return total + CetakStruk.pajak(total);
    }

    private void perbaruiStatus(Pesanan p) {
        boolean adaItem = false, semuaLunas = true;
        for (ItemPesanan r = relasi.first; r != null; r = r.next) {
            if (r.pesanan == p) {
                adaItem = true;
                semuaLunas = semuaLunas && r.lunas;
            }
        }
        p.lunas = adaItem && semuaLunas;
    }
}