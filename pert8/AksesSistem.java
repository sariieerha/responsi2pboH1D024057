public interface AksesSistem {

    // Method abstrak
    void login(String pin);
    void logout();

    // Default method
    default String getRoleAkses() {
        return "Staff Biasa";
    }
}