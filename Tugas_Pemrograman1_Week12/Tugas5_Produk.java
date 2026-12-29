package Tugas_Pemrograman1_Week12;

class Produk {
    public String nama;
    public int stok;

    Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    void setstok(int stok) {
        this.stok = stok;
    }

    int getstok() {
        return stok;
    }

    boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= stok) {
            stok = stok - jumlah;
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Produk[] daftar = new Produk[3];

        daftar[0] = new Produk("Buku", 10);
        daftar[1] = new Produk("Pensil", 15);
        daftar[2] = new Produk("Penghapus", 20);

        System.out.println("Buku : " + daftar[0].kurangiStok(3));
        System.out.println("Pensil : " + daftar[1].kurangiStok(20));
        System.out.println("Penghapus : " + daftar[2].kurangiStok(5));

        for (int i = 0; i < daftar.length; i++) {
            System.out.println(daftar[i].nama + " : " + daftar[i].getstok());
        }
    }
}
