package parent;

import child.Menu;
import child.NodePaketanMenu;
import child.PaketanMenu;

public class SLLPaket {
    public NodePaket headPaket;

    public int insertPaket(Paket data) {
        if (data == null || data.getIdPaket() == null) {
            return 0;
        }

        if (searchPaket(data.getIdPaket()) != null) {
            return 0;
        }

        NodePaket newNode = new NodePaket(data);
        NodePaket current = headPaket;

        if (headPaket == null) {
            headPaket = newNode;
        } else {
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        return 1;
    }

    public NodePaket searchPaket(String idPaket) {
        NodePaket current = headPaket;
        NodePaket hasil = null;

        while (current != null && hasil == null) {
            if (current.data.getIdPaket().equals(idPaket)) {
                hasil = current;
            } else {
                current = current.next;
            }
        }
        return hasil;
    }

    public int deletePaket(String idPaket) {
        NodePaket current = headPaket;
        NodePaket prev = null;

        while (current != null
                && !current.data.getIdPaket().equals(idPaket)) {

            prev = current;
            current = current.next;
        }

        if (current == null) {
            return 0;
        }

        if (prev == null) {
            headPaket = current.next;
        } else {
            prev.next = current.next;
        }

        current.child = null;
        current.next = null;

        return 1;
    }

    public int insertPaketanMenu(String idPaket, 
        Menu menu, 
        int jumlahPorsi) {

        NodePaket parent = searchPaket(idPaket);

        if (parent == null || menu == null || jumlahPorsi <= 0) {
            return 0;
        }

        if (searchPaketanMenu(idPaket, menu.getKode()) != null) {
            return 0;
        }

        PaketanMenu dataBaru = new PaketanMenu(menu, jumlahPorsi);

        NodePaketanMenu newNode = new NodePaketanMenu(dataBaru);
        
        // Insert First pada Child List
        newNode.next = parent.child;
        parent.child = newNode;

        return 1;
    }

    public NodePaketanMenu searchPaketanMenu(String idPaket, String kodeMenu) {
        
        NodePaket parent = searchPaket(idPaket);
        NodePaketanMenu current = null;
        NodePaketanMenu hasil = null;

        if (parent != null) {
            current = parent.child;

            while (current != null && hasil == null) {
                if (current.data.menuRef.getKode().equals(kodeMenu)) {
                    hasil = current;
                } else {
                    current = current.next;
                }
            }
        }

        return hasil;
    }

    public int deletePaketanMenu(String idPaket, String kodeMenu) {
        
        NodePaket parent = searchPaket(idPaket);

        if (parent == null) {
            return 0;
        }

        NodePaketanMenu current = parent.child;
        NodePaketanMenu prev = null;

        while (current != null
                && !current.data.menuRef.getKode().equals(kodeMenu)) {

            prev = current;
            current = current.next;
        }

        if (current == null) {
            return 0;
        }

        if (prev == null) {
            parent.child = current.next;
        } else {
            prev.next = current.next;
        }

        current.next = null;

        return 1;
    }

    public void printPaket() {

        NodePaket current = headPaket;

        if (headPaket == null) {
            System.out.println("Belum ada paket.");
        } else {
            while (current != null) {

                System.out.println("\n" + current.data.toString());
                System.out.println("Daftar Menu:");

                NodePaketanMenu currentChild = current.child;

                if (currentChild == null) {
                    System.out.println("  Belum ada menu dalam paket.");
                }

                while (currentChild != null) {
                    System.out.println("  "
                            + currentChild.data.menuRef.getNama()
                            + " | Porsi: "
                            + currentChild.data.jumlahPorsi);

                    currentChild = currentChild.next;
                }
                current = current.next;
            }
        }
    }

    public int countMenuDalamPaket(String idPaket) {
        
        NodePaket parent = searchPaket(idPaket);
        int jumlah = 0;

        if (parent != null) {
            NodePaketanMenu current = parent.child;

            while (current != null) {
                jumlah++;
                current = current.next;
            }
        }

        return jumlah;
    }

    public int countPaketDenganMenu(String kodeMenu) {
        
        NodePaket current = headPaket;
        int jumlah = 0;

        while (current != null) {

            NodePaketanMenu currentChild = current.child;
            boolean ditemukan = false;

            while (currentChild != null && !ditemukan) {

                if (currentChild.data.menuRef.getKode().equals(kodeMenu)) {
                    ditemukan = true;
                } else {
                    currentChild = currentChild.next;
                }
            }

            if (ditemukan) {
                jumlah++;
            }
            current = current.next;
        }

        return jumlah;
    }
}