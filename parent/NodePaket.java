package parent;
import child.NodePaketanMenu;

public class NodePaket {
    public Paket data;
    public NodePaket next;
    public NodePaketanMenu child;

    public NodePaket(Paket data) {
        this.data = data;
        this.next = null;
        this.child = null;
    }

    public String toString() {
        return data.toString();
    }
}