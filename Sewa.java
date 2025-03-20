class Sewa {
    private Pelanggan pelanggan;
    private Mobil mobil;
    private int durasi;
    private double totalBiaya;

    public Sewa(Pelanggan pelanggan, Mobil mobil, int durasi) {
        this.pelanggan = pelanggan;
        this.mobil = mobil;
        this.durasi = durasi;
        this.totalBiaya = mobil.getHargaSewaPerHari() * durasi;
        if (durasi > 5) {
            this.totalBiaya -= Utility.hitungDiskon(this.totalBiaya);
        }
    }

    public void prosesSewa() {
        if (mobil.isTersedia()) {
            mobil.setTersedia(false);
            cetakStruk(true);
        } else {
            cetakStruk(false);
        }
    }

    private void cetakStruk(boolean sukses) {
        System.out.println("==============================");
        System.out.println("        STRUK PENYEWAAN        ");
        System.out.println("==============================");
        pelanggan.tampilkanInfo();
        System.out.println("------------------------------");
        System.out.println("Nomor Plat     : " + mobil.getNomorPlat());
        System.out.println("Merek Mobil    : " + mobil.getMerek());
        System.out.println("Lama Sewa      : " + durasi + " hari");
        System.out.println("Total Biaya    : " + Utility.formatMataUang(totalBiaya));
        System.out.println("Status         : " + (sukses ? "Berhasil" : "Gagal - Mobil tidak tersedia"));
        System.out.println("==============================");
    }
    
}