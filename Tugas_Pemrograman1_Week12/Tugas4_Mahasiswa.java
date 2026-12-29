package Tugas_Pemrograman1_Week12;

class Mahasiswa {
    private String nama;
    private double ipk;

    Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        setIpk(ipk);
    }

    String getNama() { 
        return nama; 
    }

    double getIpk() { 
        return ipk; 
    }

    void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4.0) { 
            this.ipk = ipk; 
        }
        else { System.out.println("IPK tidak valid: " + ipk); 
            
        }
    }
}



public class Tugas4_Mahasiswa {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa("Aditya", 3.9);
        m.setIpk(4.1);                      
        m.setIpk(3.9);
        System.out.println(m.getNama() + " IPK " + m.getIpk());
    }
}
