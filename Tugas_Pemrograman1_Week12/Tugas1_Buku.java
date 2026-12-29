package Tugas_Pemrograman1_Week12;

class Buku {
    public String judul;
    public String penulis;
    public int harga;

    Buku(String id, String nama, int HargaBuku) {
        this.judul = id;
        this.penulis = nama;
        this.harga = HargaBuku;
    }

    void setJudul(String id) {
        this.judul = id;
    }

    void setPenulis(String nama) {
        this.penulis = nama;
    }

    void setHarga(int HargaBuku) {
        this.harga = HargaBuku;
    }

    String getJudul() {
        return judul;
    }

    String getPenulis() {
        return penulis;
    }
    int getHarga() {
        return harga;
    }
}


public class Tugas1_Buku {
    public static void main(String[] args) {
        Buku w1 = new Buku("Goy", "Reza", 2000000);
        System.out.println("Judul   : " + w1.getJudul());
        System.out.println("Penulis : " + w1.getPenulis());
        System.out.println("Harga   : " + w1.getHarga());
    }
}
