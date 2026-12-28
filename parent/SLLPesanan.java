package parent;

public class SLLPesanan {
    public NodePesanan head;

    public int insertPesanan(Pesanan data) {
        if (searchPesanan(data.getNoPesanan()) != null) {
            return 0;
        }

        NodePesanan nn = new NodePesanan(data);
        NodePesanan current = head;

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

    public NodePesanan searchPesanan(String noPesanan) {
        NodePesanan current = head;
        if (current == null) {
            return null;
        } else {
            if (current.data.getNoPesanan().equalsIgnoreCase(noPesanan)) {
                return current;
            } else {
                while (current != null) {
                    if (current.data.getNoPesanan().equalsIgnoreCase(noPesanan)) {
                        return current;
                    }
                    current = current.next;
                }
            }
        }
        return null;
    }

    public NodePesanan searchPesananByPelanggan(String namaPelanggan){
        NodePesanan current = head;
        NodePesanan hasil = null;

        while (current != null) {
            if (namaPelanggan != null
                    && namaPelanggan.equalsIgnoreCase(current.data.getNamaPelanggan())) {
                if (hasil == null) {
                    hasil = current;
                }
                System.out.println(current.data);
            }
            current = current.next;
        }

        if (hasil == null) {
            System.out.println("Pesanan untuk pelanggan " + namaPelanggan + " tidak ditemukan.");
        }

        return hasil;
    }

    public int deletePesanan(Pesanan data) {
        if (head == null) {
            System.out.println("List Pesanan Kosong.");
            return 0;
        }

        if (head.data.getNoPesanan().equals(data.getNoPesanan())) {
            head = head.next;
            System.out.println("Nomor Pesanan: " + data.getNoPesanan() + " telah dihapus");
            return 1;
        }

        NodePesanan current = head;

        while (current.next != null) {
            if (current.next.data.getNoPesanan().equals(data.getNoPesanan())) {
                current.next = current.next.next;
                System.out.println("Nomor Pesanan: " + data.getNoPesanan() + " telah dihapus");
                return 1;
            }
            current = current.next;
        }

        System.out.println("Nomor Pesanan: " + data.getNoPesanan() + " tidak ditemukan");
        return 0;
    }

    public void printPesanan() {
        NodePesanan current = head;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}