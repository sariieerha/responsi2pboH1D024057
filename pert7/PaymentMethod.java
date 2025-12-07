public interface PaymentMethod {

    // Method abstract
    void processPayment();
    String getPaymentDetails();
    double getTransactionFee();
    double getBalance();
}