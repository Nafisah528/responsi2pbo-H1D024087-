// Gunakan keyword untuk mewarisi class Karyawan
class Manajer extends Karyawan {
    // Deklarasikan variabel tambahan khusus Manajer (tunjangan)
    private double tunjangan;

    // Constructor
    // Tips: Gunakan 'super' untuk memanggil constructor parent
    public Manajer(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);  // Memanggil constructor parent
        this.tunjangan = tunjangan;
    }

    // Method Override tampilInfo
    // Tips: Tampilkan info dasar, lalu tambahkan info tunjangan dan total gaji
    @Override
    void tampilInfo() {
        System.out.print("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok +
                " | Tunjangan: Rp " + tunjangan);
        System.out.println("\nTotal Pendapatan: Rp " + (gajiPokok + tunjangan));
        
    }
}