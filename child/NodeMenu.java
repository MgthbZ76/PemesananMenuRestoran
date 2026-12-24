package child;

public class NodeMenu {

    public Menu data;
    public NodeMenu next;

    public NodeMenu(Menu data) {
        this.data = data;
        this.next = null;
    }

    public String toString() {
        return data.toString();
    }
}
