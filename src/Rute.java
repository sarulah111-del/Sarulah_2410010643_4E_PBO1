public class Rute {
    // Atribut (private - Encapsulation)
    private String kodeRute;
    private String asalKota;
    private String tujuanKota;
    private double jarakKm;

    // Constructor
    public Rute(String kodeRute, String asalKota, String tujuanKota, double jarakKm) {
        this.kodeRute = kodeRute;
        this.asalKota = asalKota;
        this.tujuanKota = tujuanKota;
        this.jarakKm = jarakKm;
    }

    // Accessor (Getter)
    public String getKodeRute() { return kodeRute; }
    public String getAsalKota() { return asalKota; }
    public String getTujuanKota() { return tujuanKota; }
    public double getJarakKm() { return jarakKm; }

    // Mutator (Setter)
    public void setKodeRute(String kodeRute) { this.kodeRute = kodeRute; }
    public void setAsalKota(String asalKota) { this.asalKota = asalKota; }
    public void setTujuanKota(String tujuanKota) { this.tujuanKota = tujuanKota; }
    public void setJarakKm(double jarakKm) { this.jarakKm = jarakKm; }

    @Override
    public String toString() {
        return "[" + kodeRute + "] " + asalKota + " → " + tujuanKota + " (" + jarakKm + " km)";
    }
}
