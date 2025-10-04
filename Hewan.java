public class Hewan {
    String nama;
    String jenis;

    public Hewan(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }
    
    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
    public void tidur() {
        System.out.println(nama + " sedang bobo.");
    }
     public void rolling() {
        System.out.println(nama + " sedang rolling.");
    }

    public void printInfo() {
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}
