package Tugas_Pemrograman1_Week12;

class PersegiPanjang {
    public int luas;
    public int keliling;
    public int persegi;

    PersegiPanjang(int i1, int i2, int i3) {
        this.luas = i1;
        this.keliling = i2;
        this.persegi = i3;
    }

    void setLuas(int i1) {
        this.luas = i1;
    }

    void setKeliling(int i2) {
        this.keliling = i2;
    }

    void setPersegi(int i3) {
        this.persegi = i3;
    }

    int getLuas() {
        return luas;
    }

    int getKeliling() {
        return keliling;
    }

    int getPersegi() {
        return persegi;
    }
}

public class Tugas3_PersegiPanjang {
    public static void main(String[] args) {
        PersegiPanjang w3 = new PersegiPanjang(20, 30, 20);
        if (w3.getPersegi() == w3.getLuas()) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }
    }
}
