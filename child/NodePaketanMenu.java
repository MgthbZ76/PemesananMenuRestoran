package child;

public class NodePaketanMenu {
    public PaketanMenu data;
    public NodePaketanMenu next;

    public NodePaketanMenu(PaketanMenu data) {
        this.data = data;
        this.next = null;
    }

    public String toString() {
        return data.toString();
    }
}