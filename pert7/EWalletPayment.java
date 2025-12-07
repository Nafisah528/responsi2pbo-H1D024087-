public class EWalletPayment implements PaymentMethod {
    private String serviceName;
    private double amount;
    private double balance;
    private double fee;

    // Constructor
    public EWalletPayment(String serviceName, double amount, double balance) {
        this.serviceName = serviceName;
        this.amount = amount;
        this.balance = balance;
        this.fee = 2000.0; // Biaya transaksi tetap Rp 2000
    }

    @Override
    public String processPayment() {
        double total = amount + fee;
        if (balance >= total) {
            balance -= total;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    @Override
    public String getPaymentDetails() {
        return "Pembayaran dilakukan melalui " + serviceName;
    }

    @Override
    public double getTransactionFee() {
        return fee;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    // Getter untuk amount jika diperlukan
    public double getAmount() {
        return amount;
    }

    // Getter untuk serviceName jika diperlukan
    public String getServiceName() {
        return serviceName;
    }
}