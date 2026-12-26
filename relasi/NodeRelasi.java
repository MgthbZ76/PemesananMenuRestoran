package relasi;

public class NodeRelasi {
    public Relasi data;
    public NodeRelasi next;

    public NodeRelasi(Relasi data) {
        this.data = data;
        this.next = null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
