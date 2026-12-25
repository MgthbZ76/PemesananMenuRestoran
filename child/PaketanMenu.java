package child;

public class PaketanMenu {
    public Menu menuRef;
    public int jumlahPorsi;

    //- Constructor Paket().
    //- Getter untuk masing-masing atribut.
    //- Setter untuk mengubah informasi paket.
    //- toString() untuk menampilkan informasi paket.

    public PaketanMenu(Menu menuRef, int jumlahPorsi) {
        this.menuRef = menuRef;
        this.jumlahPorsi = jumlahPorsi;
    }

    public Menu getMenuRef() {
        return menuRef;
    }

    public int getJumlahPorsi() {
        return jumlahPorsi;
    }

    public void setMenuRef(Menu menuRef) {
        this.menuRef = menuRef;
    }

    public void setJumlahPorsi(int jumlahPorsi) {
        this.jumlahPorsi = jumlahPorsi;
    }

    public String toString() {
        return 
                "Menu = " + menuRef.getNama() +
                "\nKode = " + menuRef.getKode() + 
                "\nJumlah Porsi = " + jumlahPorsi;
    }
}