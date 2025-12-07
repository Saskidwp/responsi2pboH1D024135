public class analisisMesin {
    public static void main(String[] args) {
        defaultMesin[] mesin = new defaultMesin[5];
        mesin[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        mesin[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        mesin[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        mesin[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        mesin[4] = new mesinTraktorListrik("Volta FarmX", 300, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        for (int i = 0; i < 3; i++) {
            defaultMesin m = mesin[i];
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");

        for (int i = 0; i < 3; i++) {
            defaultMesin m = mesin[i];
            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        defaultMesin terbaik = mesin[0];
        for (int i = 1; i < mesin.length; i++) {
            if (mesin[i].nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = mesin[i];
            }
        }
        System.out.println(terbaik.namaMesin + " → " + terbaik.nilaiPerforma());
        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        for (int i = 0; i < mesin.length - 1; i++) {
            for (int j = i + 1; j < mesin.length; j++) {
                if (mesin[j].nilaiPerforma() > mesin[i].nilaiPerforma()) {
                    defaultMesin temp = mesin[i];
                    mesin[i] = mesin[j];
                    mesin[j] = temp;
                }
            }
        }
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + mesin[i].namaMesin + " → " + mesin[i].nilaiPerforma());
        }
    }
}
