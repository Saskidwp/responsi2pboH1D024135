public class ProgrammerMagang implements KaryawanKontrak, AksesSistem {

    private String nama;
    private double gajiPerJam;
    private String pinRahasia;
    private boolean sedangLogin;

    public ProgrammerMagang(String nama, double gajiPerJam, String pinRahasia) {
        this.nama = nama;
        this.gajiPerJam = gajiPerJam;
        this.pinRahasia = pinRahasia;
        this.sedangLogin = false;
    }

    @Override
    public double hitungGaji(int jamKerja) {
        double totalGaji = jamKerja * gajiPerJam;
        System.out.println("Gaji " + nama + " (" + jamKerja + " jam) adalah: Rp " + totalGaji);
        return totalGaji;
    }

    @Override
    public void perpanjangKontrak(int durasiBulan) {
        System.out.println("Kontrak diperpanjang " + durasiBulan + " bulan.");
    }

    @Override
    public String getStatusCuti() {
        return "Tersedia 5 hari";
    }

    @Override
    public void login(String pin) {
        if (pinRahasia.equals(pin)) {
            if (!sedangLogin) {
                sedangLogin = true;
                System.out.println("Login Berhasil. Selamat datang, " + nama + "!");
            } else {
                System.out.println(nama + " sudah dalam keadaan login.");
            }
        } else {
            System.out.println("Login Gagal: PIN salah.");
        }
    }

    @Override
    public void logout() {
        if (sedangLogin) {
            sedangLogin = false;
            System.out.println(nama + " berhasil logout.");
        } else {
            System.out.println(nama + " belum login.");
        }
    }

    @Override
    public String getRoleAkses() {
        return "Magang IT";
    }
}
