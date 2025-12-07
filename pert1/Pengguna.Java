class Pengguna {
    // Data pribadi
    int umur;           // tahun
    double berat;       // kg
    double tinggi;      // cm

    // Konstanta faktor aktivitas (nilai tetap dan milik kelas)
    public static final double FAKTOR_AKTIVITAS = 1.2;

    // Constructor
    public Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    // 1. Menghitung BMI (fungsi)
    public double hitungBMI() {
        double tinggiMeter = tinggi / 100.0;
        return berat / (tinggiMeter * tinggiMeter);
    }

    // 2. Menampilkan kategori BMI (prosedur)
    public void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out.println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    // 3. Menghitung kebutuhan kalori (fungsi)
    public double hitungKalori() {
        return berat * FAKTOR_AKTIVITAS * 10;
    }

    // 4. Menampilkan semua informasi (prosedur)
    public void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + berat + " kg");
        System.out.println("Tinggi: " + tinggi + " cm");

        double bmi = hitungBMI();
        System.out.printf("BMI: %.2f%n", bmi);

        tampilKategori();

        System.out.println("Kebutuhan Kalori: " + (int) hitungKalori() + " kal/hari");
        System.out.println("====================================");
    }
}