package Tugas_Pemrograman1_Week12;

class Kendaraan {
    public String nama;
    public int tahunProduksi;

    Kendaraan(String nama, int tahunProduksi) {
        this.nama = nama;
        this.tahunProduksi = tahunProduksi;
    }

    void setnama(String nama) {
        this.nama = nama;
    }

    String getnama() {
        return nama;
    }

    void settahun(int tahunProduksi) {
        this.tahunProduksi = tahunProduksi;
    }

    int gettahun() {
        return tahunProduksi;
    }

    int umur(int tahunIni) {
        return tahunIni - tahunProduksi;
    }

    @Override
    public String toString() {
        return "Nama Kendaraan : " + nama +
               ", Tahun Produksi : " + tahunProduksi;
    }

    public static void main(String[] args) {
        Kendaraan k1 = new Kendaraan("Honda Vario", 2020);
        Kendaraan k2 = new Kendaraan("Toyota Avanza", 2018);

        System.out.println(k1);
        System.out.println("Umur : " + k1.umur(2026) + " tahun");

        System.out.println();

        System.out.println(k2);
        System.out.println("Umur : " + k2.umur(2026) + " tahun");
    }
}
