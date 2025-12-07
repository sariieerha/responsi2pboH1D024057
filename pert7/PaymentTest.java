public class PaymentTest {
    public static void main(String[] args) {

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");

        // Membuat objek
        EWalletPayment payment = new EWalletPayment(
                "OVO",
                150000,
                50000
        );

        // Menampilkan saldo awal
        System.out.println("Saldo awal: " + payment.getBalance());

        // Proses pembayaran
        payment.processPayment();

        // Menampilkan sisa saldo
        System.out.println("Sisa saldo: " + payment.getBalance());

        // Detail transaksi
        System.out.println("Detail Transaksi: " + payment.getPaymentDetails());
    }
}
