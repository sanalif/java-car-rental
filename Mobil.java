class Mobil {
    private String nomorPlat;
    private String merek;
    private double hargaSewaPerHari;
    private boolean tersedia;

    public Mobil() {
        this("Unknown", "Unknown", 0.0, true);
    }
    
    public Mobil(String nomorPlat, String merek, double hargaSewaPerHari, boolean tersedia) {
        this.nomorPlat = nomorPlat;
        this.merek = merek;
        this.hargaSewaPerHari = hargaSewaPerHari;
        this.tersedia = tersedia;
    }
    
    public String getNomorPlat() { return nomorPlat; }
    public String getMerek() { return merek; }
    public double getHargaSewaPerHari() { return hargaSewaPerHari; }
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }
    
    public void tampilkanInfo() {
        System.out.println(nomorPlat + "         " + merek + "    " + Utility.formatMataUang(hargaSewaPerHari) + "    " + (tersedia ? "Ya" : "Tidak"));
    }
    
}