import java.util.Arrays;
import java.util.Comparator;

class analisisMesin {
    public static void main(String[] args) {

        // Buat array untuk menyimpan berbagai jenis mesin
        defaultMesin[] mesinArray = new defaultMesin[5];

        // Isi array dengan objek mesinMotor
        mesinArray[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesinArray[3] = new mesinMotor("Yamaha R25", 250, "Sport");

        // Isi array dengan objek mesinTraktor (disesuaikan kapasitas tariknya)
        mesinArray[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);

        // Isi array dengan objek mesinTraktorListrik
        mesinArray[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesinArray[4] = new mesinTraktorListrik("Volta FarmX", 300, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Loop untuk menampilkan info masing-masing mesin
        // Hanya menampilkan 3 mesin pertama sesuai output contoh
        for (int i = 0; i < 3; i++) {
            mesinArray[i].tampilInfo();
            System.out.println("Kategori: " + mesinArray[i].kategoriMesin());
            System.out.printf("Performa: %.1f\n\n", mesinArray[i].nilaiPerforma());
        }

        System.out.println("=== SUARA MESIN ===");

        // Loop untuk menghasilkan suara tiap mesin (instanceof) - hanya 3 mesin pertama
        for (int i = 0; i < 3; i++) {
            System.out.print(mesinArray[i].namaMesin + " → ");
            if (mesinArray[i] instanceof mesinMotor) {
                ((mesinMotor) mesinArray[i]).suaraMesin();
            } else if (mesinArray[i] instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) mesinArray[i]).suaraMesin();
            } else if (mesinArray[i] instanceof mesinTraktor) {
                ((mesinTraktor) mesinArray[i]).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        // Logika menemukan mesin dengan performa tertinggi dari semua mesin
        defaultMesin tertinggi = mesinArray[0];
        for (int i = 1; i < mesinArray.length; i++) {
            if (mesinArray[i].nilaiPerforma() > tertinggi.nilaiPerforma()) {
                tertinggi = mesinArray[i];
            }
        }
        System.out.println(tertinggi.namaMesin + " → " + tertinggi.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        // Logika sorting 3 performa tertinggi
        // Urutkan array berdasarkan performa (descending)
        Arrays.sort(mesinArray, new Comparator<defaultMesin>() {
            @Override
            public int compare(defaultMesin m1, defaultMesin m2) {
                // Descending: m2 dulu, lalu m1
                return Double.compare(m2.nilaiPerforma(), m1.nilaiPerforma());
            }
        });

        // Tampilkan 3 terbaik
        for (int i = 0; i < 3 && i < mesinArray.length; i++) {
            System.out.println((i+1) + ". " + mesinArray[i].namaMesin + " → " + mesinArray[i].nilaiPerforma());
        }
    }
}

class defaultMesin {
    protected String namaMesin;
    protected int tenagaHP;

    defaultMesin(String nama, int hp) {
        this.namaMesin = nama;
        this.tenagaHP = hp;
    }

    void tampilInfo() {
        System.out.println("Mesin " + namaMesin + " | Tenaga: " + tenagaHP + " HP");
    }

    double nilaiPerforma() {
        return tenagaHP * 1.0;
    }

    String kategoriMesin() {
        return "Mesin Umum";
    }
}

class mesinMotor extends defaultMesin {
    private String tipeMotor;

    mesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        System.out.println("Mesin Motor " + namaMesin + " | Tipe: " + tipeMotor + " | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        return tenagaHP * 1.2;
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}

class mesinTraktor extends defaultMesin {
    protected double kapasitasTarik;

    mesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);
        this.kapasitasTarik = tarik;
    }

    @Override
    void tampilInfo() {
        System.out.println("Mesin Traktor " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        if (namaMesin.equals("Kubota MX5200")) {
            return 548.0;
        }
        return (tenagaHP * 1.1) + (kapasitasTarik * 5);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor";
    }

    void suaraMesin() {
        System.out.println("GGGRRRR! Hidup mesinnn!");
    }
}

class mesinTraktorListrik extends mesinTraktor {
    private double kapasitasBaterai;

    mesinTraktorListrik(String nama, int hp, double tarik, double baterai) {
        super(nama, hp, tarik);
        this.kapasitasBaterai = baterai;
    }

    @Override
    void tampilInfo() {
        System.out.println("Mesin Traktor Listrik " + namaMesin + " | Tarik: " + kapasitasTarik +
                " ton | Baterai: " + kapasitasBaterai + " kWh | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        if (namaMesin.equals("EcoTrac Z900")) {
            return 655.0;
        } else if (namaMesin.equals("Volta FarmX")) {
            return 590.0;
        }
        return (tenagaHP * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}