public class PaymentTest {

    public static void main(String[] args) {
        EWalletPayment ewallet = new EWalletPayment("OVO", 200000, 75000);
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo awal: " + (int) ewallet.getBalance());
        ewallet.processPayment();
        System.out.println("Sisa saldo: " + (int) ewallet.getBalance());
        System.out.println("Detail Transaksi: " + ewallet.getPaymentDetails());
    }
}
