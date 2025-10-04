public class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama, "Kucing");
    }

    @Override
    public void rolling() {
        System.out.println(nama + "sedang bergulang guling");
    }
}
