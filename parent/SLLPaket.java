package parent;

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

    //public int insertPaketanMenu(String idPaket, Menu menu, int jumlahPorsi) {
    
    //}

    //public NodePaketanMenu searchPaketanMenu(String idPaket, String kodeMenu) {
    
    //}

    //public int deletePaketanMenu(String idPaket, String kodeMenu) {
    
    //}

    //public void printPaket() {

    //}

    //public int countMenuDalamPaket(String idPaket) {
    
    //}

    //public int countPaketDenganMenu(String kodeMenu) {
    
    //}
}