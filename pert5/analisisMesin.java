class analisisMesin {
    public static void main(String[] args) {

        // Array mesin (polimorfisme)
        defaultMesin[] mesin = new defaultMesin[5];

        mesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesin[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // Info mesin
        for (defaultMesin m : mesin) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        // Suara mesin
        System.out.println("=== SUARA MESIN ===");
        for (defaultMesin m : mesin) {
            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        // Mencari performa tertinggi
        double maxPerforma = 0;
        defaultMesin terbaik = null;

        for (defaultMesin m : mesin) {
            if (m.nilaiPerforma() > maxPerforma) {
                maxPerforma = m.nilaiPerforma();
                terbaik = m;
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        System.out.println(terbaik.namaMesin + " → " + maxPerforma);

        // Sorting (descending)
        for (int i = 0; i < mesin.length - 1; i++) {
            for (int j = i + 1; j < mesin.length; j++) {
                if (mesin[j].nilaiPerforma() > mesin[i].nilaiPerforma()) {
                    defaultMesin temp = mesin[i];
                    mesin[i] = mesin[j];
                    mesin[j] = temp;
                }
            }
        }

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + mesin[i].namaMesin + " → " + mesin[i].nilaiPerforma());
        }
    }
}
