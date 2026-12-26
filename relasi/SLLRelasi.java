package relasi;

import child.NodeMenu;
import parent.NodePesanan;

public class SLLRelasi {
    public NodeRelasi head;

    public int insertRelasi(NodePesanan parent, 
        NodeMenu child, 
        int jumlahPorsi, 
        String catatan)
    {
        if (parent == null || child == null || jumlahPorsi <= 0) {
            return 0;
        }

        NodeRelasi current = head;
        while (current != null) {
            if (current.data.getParent().data.getNoPesanan()
                    .equalsIgnoreCase(parent.data.getNoPesanan())
                && current.data.getChild().data.getKode()
                    .equalsIgnoreCase(child.data.getKode())) {
                return 0;
            }
            current = current.next;
        }

        Relasi relasi = new Relasi(
            parent,
            child,
            jumlahPorsi,
            child.data.getNama(),
            child.data.getHarga(),
            catatan
        );
        NodeRelasi nn = new NodeRelasi(relasi);
        current = head;

        if (current == null) {
            head = nn;
        } else {
            while (current.next != null) {
                current = current.next;
            }
            current.next = nn;
        }
        return 1;
    }

    public NodeRelasi searchRelasi(NodePesanan parent, NodeMenu child){
        if (parent == null || child == null) {
            return null;
        }

        NodeRelasi current = head;
        while (current != null) {
            if (current.data.getParent() != null && current.data.getChild() != null
                && current.data.getParent().data.getNoPesanan().equalsIgnoreCase(parent.data.getNoPesanan())
                && current.data.getChild().data.getKode().equalsIgnoreCase(child.data.getKode()))
            {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public int deleteRelasi(NodePesanan parent, NodeMenu child){
        if (parent == null || child == null || head == null) {
            return 0;
        }

        if (head.data.getParent() != null && head.data.getChild() != null
            && head.data.getParent().data.getNoPesanan().equalsIgnoreCase(parent.data.getNoPesanan())
            && head.data.getChild().data.getKode().equalsIgnoreCase(child.data.getKode()))
        {
            head = head.next;
            return 1;
        }

        NodeRelasi current = head;
        while (current.next != null) {
            if (current.next.data.getParent() != null && current.next.data.getChild() != null
                && current.next.data.getParent().data.getNoPesanan().equalsIgnoreCase(parent.data.getNoPesanan())
                && current.next.data.getChild().data.getKode().equalsIgnoreCase(child.data.getKode()))
            {
                current.next = current.next.next;
                return 1;
            }
            current = current.next;
        }

        return 0;
    }

    public int ubahJumlahPorsi(NodePesanan parent, NodeMenu child, int jumlahPorsi) {
        if (jumlahPorsi <= 0) {
            return 0;
        }

        NodeRelasi relasi = searchRelasi(parent, child);
        if (relasi == null) {
            return 0;
        }

        if(relasi.data.getParent().data.isStatusBayar() == false){
            return -1;    
        }

        relasi.data.setJumlahPorsi(jumlahPorsi);
        return 1;
    }

    public int hitungPorsiMenuTerjual(String kodeMenu){
        if (kodeMenu == null) {
            return 0;
        }

        int totalPorsi = 0;
        NodeRelasi current = head;

        while (current != null) {
            if (current.data != null && current.data.getChild() != null
                && current.data.getParent() != null
                && current.data.getChild().data.getKode().equalsIgnoreCase(kodeMenu)
                && current.data.getParent().data.isStatusBayar()){
                totalPorsi += current.data.getJumlahPorsi();
            }
            current = current.next;
        }
        return totalPorsi;
    }   

    public int hitungPorsiMenuPelanggan(String namaPelanggan, String kodeMenu){
        if (namaPelanggan == null || kodeMenu == null) {
            return 0;
        }

        int totalPorsi = 0;
        NodeRelasi current = head;
        while (current != null) {
            if (current.data != null
                && current.data.getParent() != null && current.data.getChild() != null
                && current.data.getParent().data.getNamaPelanggan().equalsIgnoreCase(namaPelanggan)
                && current.data.getChild().data.getKode().equalsIgnoreCase(kodeMenu)
                && current.data.getParent().data.isStatusBayar())
            {
                totalPorsi += current.data.getJumlahPorsi();
            }
            current = current.next;
        }
        return totalPorsi;
    }


    public void printByPesanan(NodePesanan parent) {
        if (parent == null || parent.data == null) {
            System.out.println("Pesanan tidak valid.");
            return;
        }

        System.out.println(parent.data);
        System.out.println("Daftar Menu:");

        NodeRelasi current = head;
        boolean ditemukan = false;

        while (current != null) {
            if (current.data != null
                && current.data.getParent() != null && current.data.getParent().data != null
                && current.data.getParent().data.getNoPesanan().equalsIgnoreCase(parent.data.getNoPesanan()))
            {
                ditemukan = true;
                System.out.println(current.toString());
            }
            current = current.next;
        }

        if (!ditemukan) {
            System.out.println("Belum ada menu pada pesanan ini.");
        }
    }

    public void printByMenu(NodeMenu child) {
        if (child == null || child.data == null) {
            System.out.println("Menu tidak valid.");
            return;
        }

        System.out.println(child.data);
        System.out.println("Daftar Pesanan:");

        NodeRelasi current = head;
        boolean ditemukan = false;

        while (current != null) {
            if (current.data != null && current.data.getChild() != null
                && current.data.getChild().data != null
                && current.data.getChild().data.getKode().equalsIgnoreCase(child.data.getKode()))
            {
                ditemukan = true;

                NodePesanan parent = current.data.getParent();
                if (parent != null && parent.data != null) {
                    System.out.println(
                        "- No. Pesanan: " + parent.data.getNoPesanan()
                        + " | Pelanggan: " + parent.data.getNamaPelanggan()
                        + " | Porsi: " + current.data.getJumlahPorsi()
                        + " | Catatan: " + current.data.getCatatan()
                    );
                }
            }
            current = current.next;
        }

        if (!ditemukan) {
            System.out.println("Belum ada pesanan untuk menu ini.");
        }
    }

    public int countMenuPerPesanan(NodePesanan parent) {
        if (parent == null || parent.data == null) {
            return 0;
        }

        int jumlahMenu = 0;
        NodeRelasi current = head;
        while (current != null) {
            if (current.data != null
                && current.data.getParent() != null && current.data.getParent().data != null
                && current.data.getParent().data.getNoPesanan().equalsIgnoreCase(parent.data.getNoPesanan())
                && current.data.getChild() != null) {
                jumlahMenu++;
            }
            current = current.next;
        }
        return jumlahMenu;
    }

    public int countPesananPerMenu(NodeMenu child) {
        if (child == null || child.data == null) {
            return 0;
        }

        int jumlahPesanan = 0;
        NodeRelasi current = head;
        while (current != null) {
            if (current.data != null && current.data.getChild() != null
                && current.data.getChild().data != null
                && current.data.getChild().data.getKode().equalsIgnoreCase(child.data.getKode())
                && current.data.getParent() != null)
            {
                jumlahPesanan++;
            }
            current = current.next;
        }
        return jumlahPesanan;
    }
}
