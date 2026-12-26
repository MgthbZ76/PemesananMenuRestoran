package parent;

public class NodePesanan {
    public Pesanan data;
    public NodePesanan next;

    public NodePesanan(Pesanan data) {
        this.data = data;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}