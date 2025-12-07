public interface KaryawanKontrak {

    // Method abstrak
    double hitungGaji(int jamKerja);
    void perpanjangKontrak(int durasiBulan);

    // Default method
    default String getStatusCuti() {
        return "Tersedia 12 hari";
    }
}
