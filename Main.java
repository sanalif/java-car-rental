public class Main {
    public static void main(String[] args) {
        Mobil m1 = new Mobil("B1234CD", "Toyota Avanza", 300000, true);
        Mobil m2 = new Mobil("D5678EF", "Honda Civic", 500000, true);
        Pelanggan p1 = new Pelanggan("Ali", "123456789", "08123456789");
    
        System.out.println("Daftar Mobil yang Tersedia:");
        System.out.println("------------------------------------------------------");
        System.out.println("Nomor Plat      Merek           Harga Sewa      Tersedia");
        System.out.println("------------------------------------------------------");
        m1.tampilkanInfo();
        m2.tampilkanInfo();
        System.out.println("------------------------------------------------------\n");
    
        System.out.println("Memproses penyewaan...");
        Sewa sewa1 = new Sewa(p1, m1, 7);
        sewa1.prosesSewa();
        
        System.out.println("\nDaftar Mobil setelah Penyewaan:");
        System.out.println("------------------------------------------------------");
        System.out.println("Nomor Plat      Merek           Harga Sewa      Tersedia");
        System.out.println("------------------------------------------------------");
        m1.tampilkanInfo();
        m2.tampilkanInfo();
        System.out.println("------------------------------------------------------");
    }
    
}