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

        while (current != null && !current.data.getKode().equals(kode)) {
            current = current.next;
        }
        return current;
    }

    public int delete(Menu data) {
        NodeMenu current = head;
        NodeMenu sebelum = null;

        while (current != null && !current.data.getKode().equals(data.getKode())) {
            sebelum = current;
            current = current.next;
        }

        if (current == null) {
            System.out.println("Menu dengan ID " + data.getKode() + " tidak ditemukan");
            return 0;
        }

        if (sebelum == null) {
            head = current.next;
        } else {
            sebelum.next = current.next;
        }
        System.out.println("Menu dengan ID " + data.getKode() + " telah dihapus");
        return 1;
    }

    public void printMenu() {
        NodeMenu current = head;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}