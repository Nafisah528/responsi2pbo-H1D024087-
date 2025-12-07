public class PaymentTest {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");

        // Membuat objek EWalletPayment dengan saldo awal 150000, pembayaran 50000, layanan OVO
        EWalletPayment payment = new EWalletPayment("OVO", 50000.0, 150000.0);

        // Menampilkan saldo awal
        System.out.println("Saldo awal: " + (int)payment.getBalance());

        // Menampilkan nominal pembayaran
        System.out.println("Memproses pembayaran sebesar " + (int)payment.getAmount() + "...");

        // Memproses pembayaran
        String result = payment.processPayment();
        System.out.println(result);

        // Menampilkan sisa saldo setelah transaksi (jika berhasil)
        System.out.println("Sisa saldo: " + (int)payment.getBalance());

        // Menampilkan detail transaksi
        System.out.println("Detail Transaksi: " + payment.getPaymentDetails());
    }
}