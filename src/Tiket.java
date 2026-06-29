public class Tiket {
    // Atribut (private - Encapsulation)
    private String idTiket;
    private Penumpang penumpang;
    private Kapal kapal;
    private Rute rute;
    private String kelasTiket;
    protected double hargaDasar;

    // Constructor
    public Tiket(String idTiket, Penumpang penumpang, Kapal kapal, Rute rute, String kelasTiket, double hargaDasar) {
        this.idTiket = idTiket;
        this.penumpang = penumpang;
        this.kapal = kapal;
        this.rute = rute;
        this.kelasTiket = kelasTiket;
        this.hargaDasar = hargaDasar;
    }

    // Accessor (Getter)
    public String getIdTiket() { return idTiket; }
    public Penumpang getPenumpang() { return penumpang; }
    public Kapal getKapal() { return kapal; }
    public Rute getRute() { return rute; }
    public String getKelasTiket() { return kelasTiket; }
    public double getHargaDasar() { return hargaDasar; }

    // Mutator (Setter)
    public void setIdTiket(String idTiket) { this.idTiket = idTiket; }
    public void setPenumpang(Penumpang penumpang) { this.penumpang = penumpang; }
    public void setKapal(Kapal kapal) { this.kapal = kapal; }
    public void setRute(Rute rute) { this.rute = rute; }
    public void setKelasTiket(String kelasTiket) { this.kelasTiket = kelasTiket; }
    public void setHargaDasar(double hargaDasar) { this.hargaDasar = hargaDasar; }

    // Method yang bisa di-override (Polymorphism)
    public double hitungHarga() {
        return hargaDasar;
    }

    public void tampilkanInfo() {
        System.out.println("====================================");
        System.out.println("  ID Tiket     : " + idTiket);
        System.out.println("  Penumpang    : " + penumpang.getNama());
        System.out.println("  Kapal        : " + kapal.getNamaKapal());
        System.out.println("  Rute         : " + rute.getAsalKota() + " → " + rute.getTujuanKota());
        System.out.println("  Jadwal       : " + kapal.getJadwalBerangkat());
        System.out.println("  Kelas        : " + kelasTiket);
        System.out.printf("  Total Harga  : Rp %.0f%n", hitungHarga());
        System.out.println("====================================");
    }
}
