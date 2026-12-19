package Data;

public class Pesanan {
    public int nomor;
    public int meja;
    public boolean StatusBayar;
    

    public Pesanan(int nomor, int meja) {
        this.nomor = nomor;
        this.meja = meja;
        this.StatusBayar = false;
    }
}

class NodePesanan {
    Pesanan data;
    NodePesanan next;

    public NodePesanan(Pesanan data) {
        this.data = data;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }  
}
class SLLPesanan {
    NodePesanan head;

    public int insert(Pesanan data) {
        NodePesanan nn = new NodePesanan(data);
        if (head == null) {
            head = nn;
        } else {
            NodePesanan current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = nn;
        }
        return 1;
    }
}