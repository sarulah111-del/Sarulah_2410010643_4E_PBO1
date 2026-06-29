// Inheritance: TiketEksekutif mewarisi Tiket
public class TiketEksekutif extends Tiket {
    private double biayaTambahan;
    private boolean termasukMakan;

    // Constructor
    public TiketEksekutif(String idTiket, Penumpang penumpang, Kapal kapal, Rute rute, double hargaDasar, boolean termasukMakan) {
        super(idTiket, penumpang, kapal, rute, "Eksekutif", hargaDasar);
        this.biayaTambahan = 75000;
        this.termasukMakan = termasukMakan;
    }

    // Accessor & Mutator
    public double getBiayaTambahan() { return biayaTambahan; }
    public boolean isTermasukMakan() { return termasukMakan; }
    public void setBiayaTambahan(double biayaTambahan) { this.biayaTambahan = biayaTambahan; }
    public void setTermasukMakan(boolean termasukMakan) { this.termasukMakan = termasukMakan; }

    // Polymorphism: override hitungHarga()
    @Override
    public double hitungHarga() {
        double total = hargaDasar + biayaTambahan;
        if (termasukMakan) total += 35000;
        return total;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  [EKSEKUTIF] Biaya Tambahan : Rp " + (long) biayaTambahan);
        System.out.println("  [EKSEKUTIF] Termasuk Makan : " + (termasukMakan ? "Ya" : "Tidak"));
    }
}
