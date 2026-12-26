package parent;

public class Pesanan {
    private String noPesanan;
    private int noMeja;
    private String namaPelanggan;
    private boolean statusBayar = false;

    public Pesanan(String namaPelanggan, int noMeja, String noPesanan) {
        this.namaPelanggan = namaPelanggan;
        this.noMeja = noMeja;
        this.noPesanan = noPesanan;
    }

    public String getNoPesanan() {
        return noPesanan;
    }

    public int getNoMeja() {
        return noMeja;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public boolean isStatusBayar() {
        return statusBayar;
    }

    public void setStatusBayar(boolean statusBayar){
        this.statusBayar = statusBayar;
    }
    
    @Override
    public String toString() {
        return "Nomor Pesanan: " + noPesanan + 
        "\nNama Pelanggan: " + namaPelanggan + 
        "\nNo Meja: " + noMeja + 
        "\nStatus Bayar: " + statusBayar;
    }

}
