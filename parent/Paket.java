package parent;

public class Paket {
    private String idPaket;
    private String namaPaket;
    private String deskripsi;

    //- Constructor Paket().
    //- Getter untuk masing-masing atribut.
    //- Setter untuk mengubah informasi paket.
    //- toString() untuk menampilkan informasi paket.

    public Paket(String deskripsi, String idPaket, String namaPaket) {
        this.deskripsi = deskripsi;
        this.idPaket = idPaket;
        this.namaPaket = namaPaket;
    }

    public String getIdPaket() {
        return idPaket;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String toString() {
        return 
                "idPaket = " + idPaket + 
                "\nnamaPaket = " + namaPaket +
                "\ndeskripsi = " + deskripsi;
    }
} 