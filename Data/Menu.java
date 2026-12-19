package Data;

public class Menu {
    public String kode, nama, kategori;
    public int harga;
    

    public Menu(String kode, String nama, String kategori, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }
}
class NodeMenu {
    Menu data;
    NodeMenu next;

    public NodeMenu(Menu data) {
        this.data = data;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }  
}
class SLLMenu {
    NodeMenu head;

    public int insert(Menu data) {
        NodeMenu nn = new NodeMenu(data);
        if (head == null) {
            head = nn;
        } else {
            NodeMenu current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = nn;
        }
        return 1;
    }
}