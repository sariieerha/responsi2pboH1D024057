class BarangMusik {
    // State / variabel
    String kode;
    String nama;
    double harga;
    int stok;
    
    // Constructor
    BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
        this.harga = 0.0;
        this.stok = 0;
    }

    BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = 0;
    }

    BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }
    
    void ubahHarga(double hargaBaru) {
        harga = hargaBaru;
    }
    
    void tambahStok(int jumlah) {
        stok += jumlah;
    }

    void tampilInfo() {
        System.out.println("Alat musik " + nama +
                " | Kode: " + kode +
                " | Harga: Rp " + harga +
                " | Stok: " + stok + " unit");
    }
}