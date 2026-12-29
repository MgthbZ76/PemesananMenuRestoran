import child.Menu;
import child.NodeMenu;
import child.NodePaketanMenu;
import child.SLLMenu;
import parent.BSTMenu;
import parent.NodePaket;
import parent.NodePesanan;
import parent.Paket;
import parent.Pesanan;
import parent.SLLPaket;
import parent.SLLPesanan;
import relasi.NodeRelasi;
import relasi.SLLRelasi;

public class SistemPemesananRestoran {

    SLLMenu daftarMenu = null;
    SLLPaket daftarPaket = null;
    BSTMenu bstMenu = null;
    SLLPesanan daftarPesanan = null;
    SLLPesanan daftarBatal = null;
    SLLRelasi daftarRelasi = null;

    public static void main(String[] args) {
        SistemPemesananRestoran sistem = new SistemPemesananRestoran();
        sistem.runThis();
    }

    void runThis() {
        daftarMenu = new SLLMenu();
        daftarPaket = new SLLPaket();
        bstMenu = new BSTMenu();
        daftarPesanan = new SLLPesanan();
        daftarBatal = new SLLPesanan();
        daftarRelasi = new SLLRelasi();

        prosedurTambahMenu("001", "Nasi Goreng", "Makanan", 30000);
        prosedurTambahMenu("002", "Nasi Ayam Geprek", "Makanan", 45000);
        prosedurTambahMenu("003", "Es Teh", "Minuman", 25000);
        prosedurTambahMenu("004", "Es Jeruk", "Minuman", 20000);
        prosedurTambahMenu("005", "Kerupuk", "Makanan", 5000);
        System.out.println();
        prosedurShowAllMenu();
        System.out.println();
        prosedurCariMenu("002");
        System.out.println();
        prosedurUbahMenu("001", "Nasi Goreng Spesial", 35000);
        System.out.println();
        prosedurNonaktifkanMenu("005");
        System.out.println();
        prosedurHapusMenu("005");
        System.out.println();
        prosedurTambahPaket("001", "Hemat 1", "Nasi goreng dan es teh");
        prosedurTambahPaket("002", "Hemat 2", "Ayam geprek dan es jeruk");
        System.out.println();
        prosedurTambahMenuKePaket("001", "001", 1);
        prosedurTambahMenuKePaket("001", "003", 1);
        prosedurTambahMenuKePaket("002", "002", 1);
        prosedurTambahMenuKePaket("002", "004", 1);
        System.out.println();
        prosedurShowAllPaket();
        System.out.println();
        prosedurCariPaket("002");
        System.out.println();
        prosedurUbahPaket("001", "Hemat Pagi", "Paket sarapan");
        System.out.println();
        prosedurJumlahData("001", "001");
        System.out.println();
        prosedurHargaPaket("001");
        System.out.println();
        prosedurHapusMenuDariPaket("002", "004");
        System.out.println();
        prosedurHapusPaket("002");
        System.out.println();
        prosedurBuatPesanan("001", 1, "Andi");
        prosedurBuatPesanan("002", 2, "Sari");
        prosedurBuatPesanan("003", 3, "Budi");
        System.out.println();
        prosedurTambahItemPesanan("001", "002", 2);
        prosedurTambahItemPesanan("001", "004", 1);
        prosedurTambahItemPesanan("002", "003", 3);
        prosedurTambahItemPesanan("003", "001", 1);
        System.out.println();
        prosedurPesanPaket("002", "001", 1);
        System.out.println();
        prosedurUbahJumlahPorsi("001", "002", 3);
        System.out.println();
        prosedurBatalkanItem("001", "004");
        System.out.println();
        prosedurBatalkanPesanan("003");
        System.out.println();
        prosedurHitungTotal("001");
        System.out.println();
        prosedurBayarPesanan("001", 10000);
        prosedurBayarPesanan("001", 200000);
        prosedurBayarPesanan("002", 200000);
        System.out.println();
        prosedurUbahJumlahPorsi("001", "002", 5);
        System.out.println();
        prosedurStatusPesanan("001");
        prosedurStatusPesanan("003");
        System.out.println();
        prosedurCetakStruk("001");
        System.out.println();
        prosedurCetakStruk("002");
        System.out.println();
        prosedurTampilRiwayat();
        System.out.println();
        prosedurCariRiwayatPelanggan("Andi");
        System.out.println();
        prosedurLaporanPenjualan();
        System.out.println();
        prosedurMenuTerlaris();
        System.out.println();
        prosedurMenuPenjualanTerendah();
        System.out.println();
        prosedurMenuFavorit("Andi");

         // // Data masih kosong
        // prosedurShowAllMenu();
        // prosedurShowAllPaket();
        // prosedurCariMenu("001");
        // prosedurTampilRiwayat();
        // prosedurLaporanPenjualan();
        // prosedurMenuTerlaris();
        // prosedurMenuPenjualanTerendah();
        // prosedurMenuFavorit("Andi");

        // // Menu
        // prosedurTambahMenu("001", "Nasi Goreng", "Makanan", 30000);
        // prosedurTambahMenu("002", "Es Teh", "Minuman", 5000);
        // prosedurTambahMenu("001", "Mie Goreng", "Makanan", 25000); // kode dobel
        // prosedurTambahMenu("003", "Gratis", "Makanan", 0);         // harga nol
        // prosedurTambahMenu("004", "Minus", "Makanan", -5000);      // harga negatif
        // prosedurCariMenu("999");
        // prosedurUbahMenu("999", "Tidak Ada", 10000);
        // prosedurUbahMenu("001", "Nasi Goreng", -1);
        // prosedurNonaktifkanMenu("999");
        // prosedurHapusMenu("999");

        // // Paket
        // prosedurTambahPaket("P1", "Hemat", "Paket hemat");
        // prosedurTambahPaket("P1", "Dobel", "ID sama");             // ID dobel
        // prosedurTambahPaket("P2", "Kosong", "Tanpa menu");
        // prosedurTambahMenuKePaket("P1", "001", 1);
        // prosedurTambahMenuKePaket("P1", "001", 1);                 // menu dobel
        // prosedurTambahMenuKePaket("P1", "999", 1);                 // menu tidak ada
        // prosedurTambahMenuKePaket("P9", "001", 1);                 // paket tidak ada
        // prosedurTambahMenuKePaket("P1", "002", 0);                 // porsi nol
        // prosedurTambahMenuKePaket("P1", "002", -2);                // porsi negatif
        // prosedurCariPaket("P9");
        // prosedurUbahPaket("P9", "Tidak Ada", "-");
        // prosedurHargaPaket("P9");
        // prosedurHapusMenuDariPaket("P1", "999");
        // prosedurHapusPaket("P9");
        // prosedurHapusMenu("001");                                  // dipakai paket

        // // Pesanan
        // prosedurBuatPesanan("001", 1, "Andi");
        // prosedurBuatPesanan("001", 2, "Sari");                     // nomor dobel
        // prosedurHitungTotal("001");                                // masih kosong
        // prosedurBayarPesanan("001", 100000);                       // masih kosong
        // prosedurCetakStruk("001");                                 // belum dibayar
        // prosedurTambahItemPesanan("999", "001", 1);                // pesanan tidak ada
        // prosedurTambahItemPesanan("001", "999", 1);                // menu tidak ada
        // prosedurTambahItemPesanan("001", "001", 0);                // porsi nol
        // prosedurTambahItemPesanan("001", "001", -3);               // porsi negatif
        // prosedurPesanPaket("999", "P1", 1);
        // prosedurPesanPaket("001", "P9", 1);
        // prosedurPesanPaket("001", "P1", -1);
        // prosedurPesanPaket("001", "P2", 1);                        // paket kosong
        // prosedurUbahJumlahPorsi("001", "001", 2);                  // item belum ada

        // prosedurTambahItemPesanan("001", "001", 1);
        // prosedurUbahJumlahPorsi("001", "001", -1);
        // prosedurUbahJumlahPorsi("999", "001", 2);
        // prosedurBatalkanItem("001", "002");                        // item tidak ada
        // prosedurBatalkanItem("999", "001");
        // prosedurHapusPaket("P1");
        // prosedurHapusMenu("001");                                  // sudah dipesan

        // // Menu nonaktif
        // prosedurNonaktifkanMenu("002");
        // prosedurTambahItemPesanan("001", "002", 1);
        // prosedurTambahMenuKePaket("P2", "002", 1);

        // // Pembayaran dan setelah lunas
        // prosedurBayarPesanan("999", 100000);
        // prosedurBayarPesanan("001", -100000);                      // uang negatif
        // prosedurBayarPesanan("001", 1000);                         // uang kurang
        // prosedurBayarPesanan("001", 100000);                       // berhasil
        // prosedurBayarPesanan("001", 100000);                       // bayar dua kali
        // prosedurTambahItemPesanan("001", "001", 1);
        // prosedurUbahJumlahPorsi("001", "001", 5);
        // prosedurBatalkanItem("001", "001");
        // prosedurBatalkanPesanan("001");

        // // Pembatalan
        // prosedurBatalkanPesanan("999");
        // prosedurBuatPesanan("002", 2, "Sari");
        // prosedurBatalkanPesanan("002");
        // prosedurBuatPesanan("002", 3, "Budi");                     // nomor bekas batal
        // prosedurTambahItemPesanan("002", "001", 1);
        // prosedurBayarPesanan("002", 100000);
        // prosedurStatusPesanan("002");
        // prosedurStatusPesanan("999");
        // prosedurCetakStruk("999");
        // prosedurCariRiwayatPelanggan("Tono");                      // tidak ada
        // prosedurMenuFavorit("Tono");
    }

    void prosedurTambahMenu(String kode, String nama, String kategori, int harga) {
        System.out.println("Menambahkan menu baru " + nama);
        if (harga <= 0) {
            System.out.println("Harga harus lebih dari 0");
            return;
        }
        Menu menu = new Menu(kode, nama, kategori, harga);
        if (bstMenu.insert(menu) == 1) {
            daftarMenu.insert(menu);
            System.out.println("Menu berhasil ditambahkan");
        } else {
            System.out.println("Menu dengan kode " + kode + " sudah ada");
        }
    }

    void prosedurShowAllMenu() {
        System.out.println("Prosedur melihat seluruh menu");
        daftarMenu.printMenu();
    }

    void prosedurCariMenu(String kode) {
        System.out.println("Prosedur cari menu " + kode);
        Menu menu = bstMenu.search(kode);
        if (menu == null) {
            System.out.println("Menu tidak ditemukan");
        } else {
            System.out.println("Menu berhasil ditemukan: " + menu);
        }
    }

    void prosedurUbahMenu(String kode, String nama, int harga) {
        System.out.println("Prosedur ubah menu " + kode);
        Menu menu = bstMenu.search(kode);
        if (menu == null) {
            System.out.println("Menu tidak ditemukan");
        } else if (harga <= 0) {
            System.out.println("Harga harus lebih dari 0");
        } else {
            menu.setNama(nama);
            menu.setHarga(harga);
            System.out.println("Menu dengan nama " + menu.getNama() + " berhasil diubah");
        }
    }

    void prosedurNonaktifkanMenu(String kode) {
        System.out.println("Prosedur nonaktifkan menu " + kode);
        Menu menu = bstMenu.search(kode);
        if (menu == null) {
            System.out.println("Menu tidak ditemukan");
        } else {
            menu.setAktif(false);
            System.out.println("Menu dengan nama " + menu.getNama() + " berhasil dinonaktifkan");
        }
    }

    void prosedurHapusMenu(String kode) {
        System.out.println("Prosedur hapus menu " + kode);
        Menu menu = bstMenu.search(kode);
        if (menu == null) {
            System.out.println("Menu tidak ditemukan");
        } else if (daftarRelasi.countPesananPerMenu(daftarMenu.search(kode)) > 0) {
            System.out.println("Menu sudah pernah dipesan, nonaktifkan saja");
        } else {
            daftarMenu.delete(menu);
            bstMenu.delete(kode);
        }
    }

    void prosedurTambahPaket(String idPaket, String nama, String deskripsi) {
        System.out.println("Menambahkan paket baru " + nama);
        int hasil = daftarPaket.insertPaket(new Paket(deskripsi, idPaket, nama));
        if (hasil == 1) {
            System.out.println("Paket " + nama + " berhasil ditambahkan");
        } else {
            System.out.println("ID paket sudah dipakai");
        }
    }

    void prosedurTambahMenuKePaket(String idPaket, String kodeMenu, int jumlahPorsi) {
        System.out.println("Prosedur tambah menu " + kodeMenu + " ke paket " + idPaket);
        Menu menu = bstMenu.search(kodeMenu);
        if (menu == null) {
            System.out.println("Menu tidak ditemukan");
        } else if (!menu.isAktif()) {
            System.out.println("Menu sudah nonaktif");
        } else if (daftarPaket.insertPaketanMenu(idPaket, menu, jumlahPorsi) == 1) {
            System.out.println("Menu " + menu.getNama() + " berhasil ditambahkan");
        } else {
            System.out.println("Gagal menambah menu ke paket");
        }
    }

    void prosedurShowAllPaket() {
        System.out.println("======= Daftar seluruh paket =======");
        daftarPaket.printPaket();
    }

    void prosedurCariPaket(String idPaket) {
        System.out.println("Mencari paket dengan ID " + idPaket);
        NodePaket paket = daftarPaket.searchPaket(idPaket);
        if (paket == null) {
            System.out.println("Paket tidak ditemukan");
        } else {
            System.out.println(paket);
        }
    }

    void prosedurUbahPaket(String idPaket, String nama, String deskripsi) {
        System.out.println("Mengubah paket dengan ID " + idPaket);
        NodePaket paket = daftarPaket.searchPaket(idPaket);
        if (paket == null) {
            System.out.println("Paket tidak ditemukan");
        } else {
            paket.data.setNamaPaket(nama);
            paket.data.setDeskripsi(deskripsi);
            System.out.println(paket);
        }
    }

    void prosedurHapusMenuDariPaket(String idPaket, String kodeMenu) {
        System.out.println("Prosedur hapus menu dengan kode " + kodeMenu + " dari paket " + idPaket);
        if (daftarPaket.deletePaketanMenu(idPaket, kodeMenu) == 0) {
            System.out.println("Menu tidak ada di paket");
        }
        System.out.println("Menu dengan kode " + kodeMenu + " berhasil dihapus dari paket " + idPaket);
    }

    void prosedurHapusPaket(String idPaket) {
        System.out.println("Menghapus paket dengan ID " + idPaket);
        if (daftarPaket.deletePaket(idPaket) == 0) {
            System.out.println("Paket tidak ditemukan");
        }
        System.out.println("Paket dengan ID " + idPaket + " berhasil dihapus");
    }

    void prosedurJumlahData(String idPaket, String kodeMenu) {
        System.out.println("Prosedur hitung jumlah data");
        System.out.println("Jumlah menu di paket " + idPaket + ": "
                + daftarPaket.countMenuDalamPaket(idPaket));
    }

    void prosedurHargaPaket(String idPaket) {
        System.out.println("Prosedur hitung harga paket " + idPaket);
        NodePaket paket = daftarPaket.searchPaket(idPaket);
        if (paket == null) {
            System.out.println("Paket tidak ditemukan");
            return;
        }
        int subtotal = 0;
        for (NodePaketanMenu c = paket.child; c != null; c = c.next) {
            subtotal += c.data.menuRef.getHarga() * c.data.jumlahPorsi;
        }
        int pajak = subtotal * 10 / 100;
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Pajak: " + pajak);
        System.out.println("Total: " + (subtotal + pajak));
    }

    void prosedurBuatPesanan(String noPesanan, int noMeja, String nama) {
        System.out.println("======= Prosedur buat pesanan " + noPesanan + " =======");
        if (daftarPesanan.searchPesanan(noPesanan) != null) {
            System.out.println("Nomor pesanan sudah ada");
        } else if (daftarBatal.searchPesanan(noPesanan) != null) {
            System.out.println("Nomor pesanan sudah ada");
        } else {
            daftarPesanan.insertPesanan(new Pesanan(nama, noMeja, noPesanan));
            System.out.println("Pesanan atas nama " + nama + " dibuat");
        }
    }

    void prosedurTambahItemPesanan(String noPesanan, String kodeMenu, int jumlahPorsi) {
        System.out.println("Prosedur tambah item ke pesanan " + noPesanan);
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        NodeMenu menu = daftarMenu.search(kodeMenu);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (pesanan.data.isStatusBayar()) {
            System.out.println("Pesanan sudah lunas");
        } else if (bstMenu.search(kodeMenu) == null) {
            System.out.println("Menu tidak ditemukan");
        } else if (!menu.data.isAktif()) {
            System.out.println("Menu sudah nonaktif");
        } else if (jumlahPorsi <= 0) {
            System.out.println("Porsi tidak valid");
        } else if (daftarRelasi.insertRelasi(pesanan, menu, jumlahPorsi, "") == 1) {
            System.out.println("Item berhasil ditambahkan");
        } else {
            NodeRelasi lama = daftarRelasi.searchRelasi(pesanan, menu);
            if (lama != null && daftarRelasi.ubahJumlahPorsi(pesanan, menu,
                    lama.data.getJumlahPorsi() + jumlahPorsi) == 1) {
                System.out.println("Porsi item ditambah");
            } else {
                System.out.println("Gagal menambah porsi item");
            }
        }
    }

    void prosedurPesanPaket(String noPesanan, String idPaket, int jumlahPaket) {
        System.out.println("======= Prosedur pesan paket " + idPaket + " =======");
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        NodePaket paket = daftarPaket.searchPaket(idPaket);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (pesanan.data.isStatusBayar()) {
            System.out.println("Pesanan sudah lunas");
        } else if (paket == null) {
            System.out.println("Paket tidak ditemukan");
        } else if (jumlahPaket <= 0) {
            System.out.println("Jumlah paket tidak valid");
        } else if (paket.child == null) {
            System.out.println("Paket masih kosong");
        } else if (adaMenuNonaktif(paket)) {
            System.out.println("Paket berisi menu nonaktif");
        } else {
            for (NodePaketanMenu c = paket.child; c != null; c = c.next) {
                prosedurTambahItemPesanan(noPesanan, c.data.menuRef.getKode(),
                        c.data.jumlahPorsi * jumlahPaket);
            }
            System.out.println("Paket " + idPaket + " berhasil dipesan");
        }
    }

    void prosedurUbahJumlahPorsi(String noPesanan, String kodeMenu, int jumlahPorsi) {
        System.out.println("Prosedur ubah porsi pesanan " + noPesanan);
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        int hasil = daftarRelasi.ubahJumlahPorsi(pesanan, daftarMenu.search(kodeMenu), jumlahPorsi);
        if (hasil == 1) {
            System.out.println("Porsi berhasil diubah");
        } else if (hasil == -1) {
            System.out.println("Pesanan sudah lunas, tidak bisa diubah");
        } else {
            System.out.println("Gagal mengubah porsi");
        }
    }

    void prosedurBatalkanItem(String noPesanan, String kodeMenu) {
        System.out.println("======= Prosedur batalkan item " + kodeMenu + " =======");
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (pesanan.data.isStatusBayar()) {
            System.out.println("Pesanan sudah lunas, tidak bisa diubah");
        } else if (daftarRelasi.deleteRelasi(pesanan, daftarMenu.search(kodeMenu)) == 1) {
            System.out.println("Item dibatalkan");
        } else {
            System.out.println("Item tidak ada di pesanan");
        }
    }

    void prosedurBatalkanPesanan(String noPesanan) {
        System.out.println("Prosedur batalkan pesanan " + noPesanan);
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (pesanan.data.isStatusBayar()) {
            System.out.println("Pesanan sudah lunas, tidak bisa dibatalkan");
        } else {
            for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
                daftarRelasi.deleteRelasi(pesanan, m);
            }
            daftarBatal.insertPesanan(pesanan.data);
            daftarPesanan.deletePesanan(pesanan.data);
        }
    }

    void prosedurHitungTotal(String noPesanan) {
        System.out.println("Prosedur hitung total pesanan " + noPesanan);
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else {
            int subtotal = hitungSubtotal(pesanan);
            System.out.println("Subtotal: " + subtotal);
            System.out.println("Pajak: " + hitungPajak(subtotal));
            System.out.println("Total: " + (subtotal + hitungPajak(subtotal)));
        }
    }

    void prosedurBayarPesanan(String noPesanan, int uang) {
        System.out.println("Prosedur bayar pesanan " + noPesanan);
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (pesanan.data.isStatusBayar()) {
            System.out.println("Pesanan sudah lunas, tidak bisa dibayar lagi");
        } else if (daftarRelasi.countMenuPerPesanan(pesanan) == 0) {
            System.out.println("Pesanan masih kosong");
        } else if (uang < hitungTotal(pesanan)) {
            System.out.println("Uang kurang, total: " + hitungTotal(pesanan));
        } else {
            pesanan.data.setStatusBayar(true);
            System.out.println("Lunas, kembalian: " + (uang - hitungTotal(pesanan)));
        }
    }

    void prosedurStatusPesanan(String noPesanan) {
        System.out.println("Prosedur status pesanan " + noPesanan);
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        if (daftarBatal.searchPesanan(noPesanan) != null) {
            System.out.println("Status: Dibatalkan");
        } else if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (pesanan.data.isStatusBayar()) {
            System.out.println("Status: Lunas");
        } else {
            System.out.println("Status: Belum dibayar");
        }
    }

    void prosedurCetakStruk(String noPesanan) {
        System.out.println("======= Prosedur cetak struk " + noPesanan + " =======");
        NodePesanan pesanan = daftarPesanan.searchPesanan(noPesanan);
        if (pesanan == null) {
            System.out.println("Pesanan tidak ditemukan");
        } else if (!pesanan.data.isStatusBayar()) {
            System.out.println("Pesanan belum dibayar");
        } else {
            daftarRelasi.printByPesanan(pesanan);
            prosedurHitungTotal(noPesanan);
        }
    }

    void prosedurTampilRiwayat() {
        System.out.println("======= Prosedur riwayat transaksi =======");
        for (NodePesanan p = daftarPesanan.head; p != null; p = p.next) {
            if (p.data.isStatusBayar()) {
                System.out.println(p.data.getNoPesanan() + " | " + p.data.getNamaPelanggan()
                        + " | Lunas | " + hitungTotal(p));
            }
        }
        for (NodePesanan p = daftarBatal.head; p != null; p = p.next) {
            System.out.println(p.data.getNoPesanan() + " | " + p.data.getNamaPelanggan()
                    + " | Dibatalkan");
        }
    }

    void prosedurCariRiwayatPelanggan(String namaPelanggan) {
        System.out.println("======= Prosedur cari riwayat pelanggan " + namaPelanggan + " =======");
        System.out.println("Pesanan tercatat");
        daftarPesanan.searchPesananByPelanggan(namaPelanggan);
        System.out.println("Pesanan dibatalkan");
        daftarBatal.searchPesananByPelanggan(namaPelanggan);
    }

    void prosedurLaporanPenjualan() {
        System.out.println("======= Prosedur laporan penjualan =======");
        for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
            System.out.println(m.data.getNama() + ": " + terjual(m) + " porsi");
        }
        int transaksi = 0;
        int pendapatan = 0;
        int totalPajak = 0;
        for (NodePesanan p = daftarPesanan.head; p != null; p = p.next) {
            if (p.data.isStatusBayar()) {
                transaksi++;
                int subtotal = hitungSubtotal(p);
                pendapatan += subtotal;
                totalPajak += hitungPajak(subtotal);
            }
        }
        System.out.println("Jumlah transaksi: " + transaksi);
        System.out.println("Total pendapatan (tanpa pajak): " + pendapatan);
        System.out.println("Total pajak: " + totalPajak);
        System.out.println("Total uang diterima: " + (pendapatan + totalPajak));
    }

    void prosedurMenuTerlaris() {
        System.out.println("Prosedur menu terlaris");
        int max = 0;
        for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
            if (terjual(m) > max) {
                max = terjual(m);
            }
        }
        if (max == 0) {
            System.out.println("Belum ada penjualan");
        } else {
            tampilMenuTerjual(max);
        }
    }

    void prosedurMenuPenjualanTerendah() {
        System.out.println("Prosedur menu penjualan terendah");
        if (daftarMenu.head == null) {
            System.out.println("Daftar menu kosong");
            return;
        }
        int min = Integer.MAX_VALUE;
        for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
            if (terjual(m) < min) {
                min = terjual(m);
            }
        }
        tampilMenuTerjual(min);
    }

    void prosedurMenuFavorit(String namaPelanggan) {
        System.out.println("Prosedur menu favorit " + namaPelanggan);
        int max = 0;
        for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
            int porsi = daftarRelasi.hitungPorsiMenuPelanggan(namaPelanggan, m.data.getKode());
            if (porsi > max) {
                max = porsi;
            }
        }
        if (max == 0) {
            System.out.println("Belum ada transaksi");
            return;
        }
        for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
            if (daftarRelasi.hitungPorsiMenuPelanggan(namaPelanggan, m.data.getKode()) == max) {
                System.out.println(m.data.getNama() + ": " + max + " porsi");
            }
        }
    }

    boolean adaMenuNonaktif(NodePaket paket) {
        for (NodePaketanMenu c = paket.child; c != null; c = c.next) {
            if (!c.data.menuRef.isAktif()) {
                return true;
            }
        }
        return false;
    }

    int hitungSubtotal(NodePesanan pesanan) {
        int subtotal = 0;
        for (NodeRelasi r = daftarRelasi.head; r != null; r = r.next) {
            if (r.data.getParent() == pesanan) {
                subtotal += r.data.getHargaSaatPesan() * r.data.getJumlahPorsi();
            }
        }
        return subtotal;
    }

    int hitungPajak(int subtotal) {
        return subtotal * 10 / 100;
    }

    int hitungTotal(NodePesanan pesanan) {
        int subtotal = hitungSubtotal(pesanan);
        return subtotal + hitungPajak(subtotal);
    }

    int terjual(NodeMenu menu) {
        return daftarRelasi.hitungPorsiMenuTerjual(menu.data.getKode());
    }

    void tampilMenuTerjual(int porsi) {
        for (NodeMenu m = daftarMenu.head; m != null; m = m.next) {
            if (terjual(m) == porsi) {
                System.out.println(m.data.getNama() + ": " + porsi + " porsi");
            }
        }
    }
}