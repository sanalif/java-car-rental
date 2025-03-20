class Utility {
    public static double hitungDiskon(double total) {
        return total * 0.10;
    }

    public static String formatMataUang(double angka) {
        int bagianDesimal = (int) ((angka - (int) angka) * 100);
        return "Rp" + (int) angka + "," + (bagianDesimal < 10 ? "0" : "") + bagianDesimal;
    }
    
}