public class Anjing extends Hewan {
    public Anjing(String nama) {
        super(nama, "Anjing");
    }
    @Override
    public void rolling() {
        System.out.println(nama + " berguling.");
    }
}
