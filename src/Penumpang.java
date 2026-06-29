public class Penumpang {
    // Atribut (private - Encapsulation)
    private String idPenumpang;
    private String nama;
    private String noKtp;
    private String noTelp;

    // Constructor
    public Penumpang(String idPenumpang, String nama, String noKtp, String noTelp) {
        this.idPenumpang = idPenumpang;
        this.nama = nama;
        this.noKtp = noKtp;
        this.noTelp = noTelp;
    }

    // Accessor (Getter)
    public String getIdPenumpang() { return idPenumpang; }
    public String getNama() { return nama; }
    public String getNoKtp() { return noKtp; }
    public String getNoTelp() { return noTelp; }

    // Mutator (Setter)
    public void setIdPenumpang(String idPenumpang) { this.idPenumpang = idPenumpang; }
    public void setNama(String nama) { this.nama = nama; }
    public void setNoKtp(String noKtp) { this.noKtp = noKtp; }
    public void setNoTelp(String noTelp) { this.noTelp = noTelp; }

    @Override
    public String toString() {
        return "[" + idPenumpang + "] " + nama + " | KTP: " + noKtp + " | Telp: " + noTelp;
    }
}
