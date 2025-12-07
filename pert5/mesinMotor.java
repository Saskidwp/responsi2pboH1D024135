class mesinMotor extends defaultMesin {
    String tipeMotor;

    mesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        System.out.println(
            "Mesin Motor " + namaMesin +
            " | Tipe: " + tipeMotor +
            " | Tenaga: " + tenagaHP + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        if (namaMesin.equals("Honda Supra X")) {
            return 150.0;
        }
        return tenagaHP * 1.2;
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    void suaraMesin() {
        System.out.println(namaMesin + " → Brummm! Mesin motor menyala!");
    }
}
