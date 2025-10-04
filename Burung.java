public class Burung extends Hewan {
    public Burung(String nama) {
        super(nama, "Burung");
    }
    @Override
    public void rolling() {
        System.out.println(nama + " berguling di atas genteng.");
    }
}
