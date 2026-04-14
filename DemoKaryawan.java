/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package minggu.pkg9;

/**
 *
 * @author ASUZ
 */
class Karyawan {
    String nama;
    int gajiPokok = 3000000;
    
    Karyawan(String nama) {
        this.nama = nama;
    }
    
    public int hitungGaji() {
        return gajiPokok;
    }
    
    public String jabatan() {
        return "Karyawan biasa";
    }
}

// Class anak: Manager
class Manager extends Karyawan {
    int tunjangan = 2000000;
    
    Manager(String nama) {
        super(nama);
    }
    
    @Override
    public int hitungGaji() {
        return gajiPokok + tunjangan;
    }
    
    @Override
    public String jabatan() {
        return "Manager";
    }
}

// Class anak: Programmer
class Programmer extends Karyawan {
    int bonusProject = 1500000;
    
    Programmer(String nama) {
        super(nama);
    }
    
    @Override
    public int hitungGaji() {
        return gajiPokok + bonusProject;
    }
    
    @Override
    public String jabatan() {
        return "Programmer";
    }
}

// Class anak: Sales
class Sales extends Karyawan {
    int komisi = 500000;
    
    Sales(String nama) {
        super(nama);
    }
    
    @Override
    public int hitungGaji() {
        return gajiPokok + komisi;
    }
    
    @Override
    public String jabatan() {
        return "Sales";
    }
}

// Class utama
public class DemoKaryawan {
    public static void main(String[] args) {
        Karyawan k1 = new Manager("Budi");
        Karyawan k2 = new Programmer("Ani");
        Karyawan k3 = new Sales("Citra");
        Karyawan k4 = new Karyawan("Dedi");
        
        System.out.println(k1.jabatan() + " " + k1.nama + " → Gaji: Rp" + k1.hitungGaji());
        System.out.println(k2.jabatan() + " " + k2.nama + " → Gaji: Rp" + k2.hitungGaji());
        System.out.println(k3.jabatan() + " " + k3.nama + " → Gaji: Rp" + k3.hitungGaji());
        System.out.println(k4.jabatan() + " " + k4.nama + " → Gaji: Rp" + k4.hitungGaji());
    }
}