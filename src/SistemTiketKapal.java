import java.util.Scanner;

public class SistemTiketKapal {

    // Array untuk menyimpan data
    static Tiket[] daftarTiket = new Tiket[100];
    static Penumpang[] daftarPenumpang = new Penumpang[100];
    static int jumlahTiket = 0;
    static int jumlahPenumpang = 0;

    // Data kapal & rute (Array)
    static Kapal[] daftarKapal = {
        new Kapal("K001", "KM Barito Jaya", 50, "07:00 WIB"),
        new Kapal("K002", "KM Sungai Raya", 80, "10:00 WIB"),
        new Kapal("K003", "KM Martapura Express", 60, "14:00 WIB")
    };

    static Rute[] daftarRute = {
        new Rute("R001", "Banjarmasin", "Barito Kuala", 35.5),
        new Rute("R002", "Banjarmasin", "Marabahan", 78.2),
        new Rute("R003", "Banjarmasin", "Kuala Kapuas", 120.0),
        new Rute("R004", "Banjarmasin", "Pulau Petak", 95.5)
    };

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   SISTEM PEMESANAN TIKET KAPAL           ║");
        System.out.println("║   Sungai Barito - Banjarmasin            ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            tampilkanMenu();
            // Error Handling: validasi input menu
            try {
                int pilihan = Integer.parseInt(scanner.nextLine().trim());
                // Seleksi
                switch (pilihan) {
                    case 1: daftarKapal(); break;
                    case 2: daftarRuteYangAda(); break;
                    case 3: pesanTiket(); break;
                    case 4: pesanTiketEksekutif(); break;
                    case 5: lihatSemuaTiket(); break;
                    case 6: cariTiket(); break;
                    case 7: laporan(); break;
                    case 0:
                        System.out.println("\nTerima kasih telah menggunakan layanan kami!");
                        System.out.println("Selamat berlayar di Sungai Barito! 🚢");
                        running = false;
                        break;
                    default:
                        System.out.println("⚠ Pilihan tidak valid! Masukkan angka 0-7.");
                }
            } catch (NumberFormatException e) {
                // Error Handling: input bukan angka
                System.out.println("⚠ Input tidak valid! Harap masukkan angka.");
            }
        }
        scanner.close();
    }

    static void tampilkanMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│           MENU UTAMA        │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│ 1. Lihat Daftar Kapal       │");
        System.out.println("│ 2. Lihat Daftar Rute        │");
        System.out.println("│ 3. Pesan Tiket Reguler      │");
        System.out.println("│ 4. Pesan Tiket Eksekutif    │");
        System.out.println("│ 5. Lihat Semua Tiket        │");
        System.out.println("│ 6. Cari Tiket               │");
        System.out.println("│ 7. Laporan Pendapatan       │");
        System.out.println("│ 0. Keluar                   │");
        System.out.println("└─────────────────────────────┘");
        System.out.print("Pilihan Anda: ");
    }

    static void daftarKapal() {
        System.out.println("\n═══ DAFTAR KAPAL TERSEDIA ═══");
        // Perulangan
        for (int i = 0; i < daftarKapal.length; i++) {
            System.out.println((i + 1) + ". " + daftarKapal[i]);
        }
    }

    static void daftarRuteYangAda() {
        System.out.println("\n═══ DAFTAR RUTE TERSEDIA ═══");
        // Perulangan
        for (int i = 0; i < daftarRute.length; i++) {
            System.out.printf("%d. %-40s | Harga Dasar: Rp %.0f%n",
                (i + 1), daftarRute[i].toString(), hitungHargaDasar(daftarRute[i].getJarakKm()));
        }
    }

    static double hitungHargaDasar(double jarakKm) {
        return jarakKm * 1500; // Rp 1.500 per km
    }

    static void pesanTiket() {
        System.out.println("\n═══ PESAN TIKET REGULER ═══");
        try {
            // Input data penumpang (IO Sederhana)
            System.out.print("Nama Penumpang  : ");
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) throw new IllegalArgumentException("Nama tidak boleh kosong!");

            System.out.print("Nomor KTP       : ");
            String ktp = scanner.nextLine().trim();
            if (ktp.length() != 16) throw new IllegalArgumentException("Nomor KTP harus 16 digit!");

            System.out.print("Nomor Telepon   : ");
            String telp = scanner.nextLine().trim();

            // Pilih kapal
            daftarKapal();
            System.out.print("Pilih Kapal (1-3): ");
            int pKapal = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (pKapal < 0 || pKapal >= daftarKapal.length)
                throw new IllegalArgumentException("Pilihan kapal tidak valid!");

            // Pilih rute
            daftarRuteYangAda();
            System.out.print("Pilih Rute (1-4): ");
            int pRute = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (pRute < 0 || pRute >= daftarRute.length)
                throw new IllegalArgumentException("Pilihan rute tidak valid!");

            // Buat object (Object)
            String idP = "P" + String.format("%03d", jumlahPenumpang + 1);
            Penumpang penumpang = new Penumpang(idP, nama, ktp, telp);
            daftarPenumpang[jumlahPenumpang++] = penumpang;

            String idT = "T" + String.format("%03d", jumlahTiket + 1);
            double harga = hitungHargaDasar(daftarRute[pRute].getJarakKm());
            Tiket tiket = new Tiket(idT, penumpang, daftarKapal[pKapal], daftarRute[pRute], "Reguler", harga);
            daftarTiket[jumlahTiket++] = tiket;

            System.out.println("\n✅ Tiket berhasil dipesan!");
            tiket.tampilkanInfo();

        } catch (NumberFormatException e) {
            System.out.println("⚠ Error: Input nomor tidak valid! " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("⚠ Error: Kapasitas penyimpanan tiket penuh!");
        }
    }

    static void pesanTiketEksekutif() {
        System.out.println("\n═══ PESAN TIKET EKSEKUTIF ═══");
        try {
            System.out.print("Nama Penumpang  : ");
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) throw new IllegalArgumentException("Nama tidak boleh kosong!");

            System.out.print("Nomor KTP       : ");
            String ktp = scanner.nextLine().trim();
            if (ktp.length() != 16) throw new IllegalArgumentException("Nomor KTP harus 16 digit!");

            System.out.print("Nomor Telepon   : ");
            String telp = scanner.nextLine().trim();

            daftarKapal();
            System.out.print("Pilih Kapal (1-3): ");
            int pKapal = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (pKapal < 0 || pKapal >= daftarKapal.length)
                throw new IllegalArgumentException("Pilihan kapal tidak valid!");

            daftarRuteYangAda();
            System.out.print("Pilih Rute (1-4): ");
            int pRute = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (pRute < 0 || pRute >= daftarRute.length)
                throw new IllegalArgumentException("Pilihan rute tidak valid!");

            // Seleksi: pilihan makan
            System.out.print("Termasuk makan? (y/n): ");
            String inputMakan = scanner.nextLine().trim().toLowerCase();
            boolean makan = inputMakan.equals("y");

            String idP = "P" + String.format("%03d", jumlahPenumpang + 1);
            Penumpang penumpang = new Penumpang(idP, nama, ktp, telp);
            daftarPenumpang[jumlahPenumpang++] = penumpang;

            String idT = "T" + String.format("%03d", jumlahTiket + 1);
            double harga = hitungHargaDasar(daftarRute[pRute].getJarakKm());

            // Object TiketEksekutif (Inheritance + Polymorphism)
            TiketEksekutif tiket = new TiketEksekutif(idT, penumpang, daftarKapal[pKapal], daftarRute[pRute], harga, makan);
            daftarTiket[jumlahTiket++] = tiket;

            System.out.println("\n✅ Tiket Eksekutif berhasil dipesan!");
            tiket.tampilkanInfo();

        } catch (NumberFormatException e) {
            System.out.println("⚠ Error: Input nomor tidak valid!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("⚠ Error: Kapasitas penyimpanan tiket penuh!");
        }
    }

    static void lihatSemuaTiket() {
        System.out.println("\n═══ DAFTAR SEMUA TIKET ═══");
        if (jumlahTiket == 0) {
            System.out.println("Belum ada tiket yang dipesan.");
            return;
        }
        // Perulangan array tiket
        for (int i = 0; i < jumlahTiket; i++) {
            System.out.println("\nTiket ke-" + (i + 1) + ":");
            daftarTiket[i].tampilkanInfo(); // Polymorphism saat dipanggil
        }
    }

    static void cariTiket() {
        System.out.println("\n═══ CARI TIKET ═══");
        System.out.print("Masukkan ID Tiket (contoh: T001): ");
        String idCari = scanner.nextLine().trim().toUpperCase();

        boolean ditemukan = false;
        // Perulangan pencarian
        for (int i = 0; i < jumlahTiket; i++) {
            if (daftarTiket[i].getIdTiket().equals(idCari)) {
                System.out.println("✅ Tiket ditemukan!");
                daftarTiket[i].tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        // Seleksi
        if (!ditemukan) {
            System.out.println("⚠ Tiket dengan ID " + idCari + " tidak ditemukan.");
        }
    }

    static void laporan() {
        System.out.println("\n═══ LAPORAN PENDAPATAN ═══");
        if (jumlahTiket == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        double totalPendapatan = 0;
        int jumlahReguler = 0;
        int jumlahEksekutif = 0;

        // Perulangan & seleksi untuk hitung laporan
        for (int i = 0; i < jumlahTiket; i++) {
            totalPendapatan += daftarTiket[i].hitungHarga(); // Polymorphism
            if (daftarTiket[i] instanceof TiketEksekutif) {
                jumlahEksekutif++;
            } else {
                jumlahReguler++;
            }
        }

        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│         RINGKASAN LAPORAN       │");
        System.out.println("├─────────────────────────────────┤");
        System.out.printf("│ Total Tiket Terjual : %-9d │%n", jumlahTiket);
        System.out.printf("│ Tiket Reguler       : %-9d │%n", jumlahReguler);
        System.out.printf("│ Tiket Eksekutif     : %-9d │%n", jumlahEksekutif);
        System.out.printf("│ Total Pendapatan    : Rp %-7.0f│%n", totalPendapatan);
        System.out.println("└─────────────────────────────────┘");
    }
}
