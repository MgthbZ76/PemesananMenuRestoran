package parent;

public class NodePesanan {
    public Pesanan data;
    public NodePesanan next;

    public NodePesanan(Pesanan data) {
        this.data = data;
        this.next = null;
    }

    public String toString() {
        return data.toString();
    }
}