public class UjiPengguna {
    public static void main(String[] args) {
        // Data uji coba: umur 25, berat 60 kg, tinggi 170 cm
        Pengguna p = new Pengguna(25, 60.0, 170.0);

        // Tampilkan seluruh informasi
        p.tampilInfo();

        // Demonstrasi konstanta final (komentar: kode di bawah ini jika
        // tidak dikomentari akan menyebabkan error kompilasi)
        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + p.faktorAktivitas);
        System.out.println("Faktor aktivitas bersifat final (konstan)");
        System.out.println("Artinya nilai ini tidak bisa diubah setelah diinisialisasi");
        System.out.println("\nJika kita mencoba menulis:");
        System.out.println("p.faktorAktivitas = 1.5;");
        System.out.println("\nMaka compiler akan menolak dengan error:");
        System.out.println("'cannot assign a value to final variable faktorAktivitas'");

        // contoh baris yang GAGAL jika di-uncomment:
        // p.faktorAktivitas = 1.5; // <-- ERROR: cannot assign a value to final variable
    }
}
