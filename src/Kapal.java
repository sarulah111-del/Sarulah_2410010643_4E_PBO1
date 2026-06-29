public class Kapal {
    // Atribut (private - Encapsulation)
    private String idKapal;
    private String namaKapal;
    private int kapasitas;
    private String jadwalBerangkat;

    // Constructor
    public Kapal(String idKapal, String namaKapal, int kapasitas, String jadwalBerangkat) {
        this.idKapal = idKapal;
        this.namaKapal = namaKapal;
        this.kapasitas = kapasitas;
        this.jadwalBerangkat = jadwalBerangkat;
    }

    // Accessor (Getter)
    public String getIdKapal() { return idKapal; }
    public String getNamaKapal() { return namaKapal; }
    public int getKapasitas() { return kapasitas; }
    public String getJadwalBerangkat() { return jadwalBerangkat; }

    // Mutator (Setter)
    public void setIdKapal(String idKapal) { this.idKapal = idKapal; }
    public void setNamaKapal(String namaKapal) { this.namaKapal = namaKapal; }
    public void setKapasitas(int kapasitas) { this.kapasitas = kapasitas; }
    public void setJadwalBerangkat(String jadwalBerangkat) { this.jadwalBerangkat = jadwalBerangkat; }

    @Override
    public String toString() {
        return "[" + idKapal + "] " + namaKapal + " | Kapasitas: " + kapasitas + " | Berangkat: " + jadwalBerangkat;
    }
}
