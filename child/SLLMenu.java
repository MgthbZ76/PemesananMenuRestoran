package child;

public class SLLMenu {

    public NodeMenu head;

    public int insert(Menu data) {
        if (search(data.getKode()) != null) {
            return 0;
        }
        NodeMenu nn = new NodeMenu(data);
        NodeMenu current = head;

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

    public NodeMenu search(String kode) {
        NodeMenu current = head;
        while (current != null) {
            if (current.data.getKode().equals(kode)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void printList() {
        NodeMenu current = head;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}
