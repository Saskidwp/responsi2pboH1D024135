public class EWalletPayment implements PaymentMethod {

    private String namaLayanan;
    private double nominalPembayaran;
    private double saldo;

    public EWalletPayment(String namaLayanan, double saldo, double nominalPembayaran) {
        this.namaLayanan = namaLayanan;
        this.saldo = saldo;
        this.nominalPembayaran = nominalPembayaran;
    }

    @Override
    public void processPayment() {
        System.out.println("Memproses pembayaran sebesar " + (int) nominalPembayaran + "...");

        double total = nominalPembayaran + getTransactionFee();

        if (saldo >= total) {
            saldo -= total;
            System.out.println("Pembayaran berhasil!");
        } else {
            System.out.println("Pembayaran gagal! Saldo tidak cukup.");
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Pembayaran dilakukan melalui " + namaLayanan;
    }

    @Override
    public double getTransactionFee() {
        return 2000;
    }

    @Override
    public double getBalance() {
        return saldo;
    }
}
