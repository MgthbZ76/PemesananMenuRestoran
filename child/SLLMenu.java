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
        
        if (current == null) {
            return null;
        } else {
            while (current != null) {
                if (current.data.getKode().equals(kode)) {
                    return current;
                }
            current = current.next;
            }
        }
        return null;
    }

    public int delete(Menu data) {
        if(head == null){
            System.out.println("List Kosong");
            return 0;
        }else {
            if(head.data.getKode() == data.getKode()){
                head = head.next;
                System.out.println("Menu dengan ID " + data.getKode() + " telah dihapus");
                return 0;
            }
            
            NodeMenu current = head;
            
            while(current.next != null){
                if(current.next.data.getKode() == data.getKode()){
                    current.next = current.next.next;
                    System.out.println("Menu dengan ID " + data.getKode() + " telah dihapus");
                    return 0;
                }
                
                current = current.next;
            }
        }
        System.out.println("Menu dengan ID " + data.getKode() + " tidak ditemukan");
        return 0;
    }


    public void printMenu() {
        NodeMenu current = head;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}
