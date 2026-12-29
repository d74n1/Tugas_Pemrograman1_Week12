package Tugas_Pemrograman1_Week12;

class Pelanggan {
    public String nama;
    public static int jumlah = 0;

    Pelanggan(String nama) {
        this.nama = nama;
        jumlah++;
    }

    void setnama(String nama) {
        this.nama = nama;
    }

    String getnama() {
        return nama;
    }

    public static void main(String[] args) {
        Pelanggan p1 = new Pelanggan("iklil");
        Pelanggan p2 = new Pelanggan("ramdhan");
        Pelanggan p3 = new Pelanggan("el");

        System.out.println("Pelanggan 1 : " + p1.getnama());
        System.out.println("Pelanggan 2 : " + p2.getnama());
        System.out.println("Pelanggan 3 : " + p3.getnama());

        System.out.println("Jumlah Pelanggan : " + Pelanggan.jumlah);
    }
}
