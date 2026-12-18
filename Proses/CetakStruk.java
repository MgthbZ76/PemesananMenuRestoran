package Proses;

import Data.ItemPesanan;
import Data.Pesanan;
import StrukturData.DaftarPesanan;
import StrukturData.RelasiPesanan;

public class CetakStruk {
    public static final int PAJAK = 10;

    private final DaftarPesanan pesanan;
    private final RelasiPesanan relasi;

    public CetakStruk(DaftarPesanan pesanan, RelasiPesanan relasi) {
        this.pesanan = pesanan;
        this.relasi = relasi;
    }

    public static int pajak(int subtotal) {
        return subtotal * PAJAK / 100;
    }

    public String susun(int nomor) {
        Pesanan p = pesanan.cari(nomor);
        if (p == null) return "Pesanan tidak ditemukan.";
        StringBuilder s = new StringBuilder("===== STRUK No " + p.nomor + " | Meja " + p.meja + " =====\n");
        int total = 0;
        for (ItemPesanan r = relasi.first; r != null; r = r.next) {
            if (r.pesanan != p) continue;
            s.append(r.menu.nama).append("  ").append(r.porsi).append(" x ").append(r.harga)
             .append(" = ").append(r.subtotal()).append(r.lunas ? " [lunas]" : "").append('\n');
            if (!r.catatan.isEmpty()) s.append("  Catatan: ").append(r.catatan).append('\n');
            total += r.subtotal();
        }
        int pajak = pajak(total);
        s.append("Subtotal : Rp").append(total).append('\n');
        s.append("Pajak    : Rp").append(pajak).append('\n');
        s.append("Total    : Rp").append(total + pajak).append('\n');
        s.append("Status   : ").append(p.lunas ? "Lunas" : "Belum bayar");
        return s.toString();
    }
}