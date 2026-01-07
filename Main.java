// Single Responsibility   Principle

// 1 class memiliki 3 tugas
class UserBuruk {
    void hitungGaji(){System.out.println("Hitung Gaji");}
    void simpanDB(){System.out.println("Simpan DB");}
    void kirimEmail(){System.out.println("Kirim Email");}
}

// 1 class memiliki 1 tugas
class User {String nama;}

class GajiServices{ void hitung(){System.out.println("Hitung Gaji");}}

class EmailServices{ void kirim(){System.out.println("Kirim Email");}}



// Open/Close Principle

//if-else yang buruk
class DiskonBuruk {
    int hitung(String tipe, int harga){
        if (tipe.equals("LEBARAN")) return harga /2;
        if (tipe.equals("NATAL")) return harga * 7 / 10;
        return harga;
    }
}

// Best Practice menggunakan Interface
interface Diskon {
    int hitung(int harga);
}

class DiskonLebaran implements Diskon {
    public int hitung(int harga) {return harga /2;}
}
class DiskonNatal implements Diskon {
    public int hitung(int harga) {return harga *7/10;}
}


// Demo 
public class Main {
    public static void main(String[] args){
        // SRP Demo
        System.out.println(" === SRP DEMO === ");
        new GajiServices().hitung();
        new EmailServices().kirim();
        
        
        // OCP Demo
        System.out.println(" === OCP DEMO === ");
        Diskon lebaran =  new DiskonLebaran();
        System.out.println("Lebaran: " + lebaran.hitung(100000));
        
        
        Diskon natal = new DiskonNatal();
        System.out.println("Natal: " + natal.hitung(100000));
    }
}