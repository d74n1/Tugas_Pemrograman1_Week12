package Tugas_Pemrograman1_Week12;

class Lingkaran {
    public int luas;
    public int keliling;

    Lingkaran(int isi1, int isi2) {
        this.luas = isi1;
        this.keliling = isi2;
    }

    void setLuas(int isi1) {
        this.luas = isi1;
    }

    void setKeliling(int isi2) {
        this.keliling = isi2;
    }

    int getLuas() {
        return luas;
    }

    int getKeliling() {
        return keliling;
    }
}



public class Tugas2_Lingkaran {
    public static void main(String[] args) {
        Lingkaran w2 = new Lingkaran(50, 25);
        System.out.println("Luas     : " + w2.getLuas());
        System.out.println("Keliling : " + w2.getKeliling());
    }
}
