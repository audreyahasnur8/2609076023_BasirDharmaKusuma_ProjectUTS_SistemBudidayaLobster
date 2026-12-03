import java.util.Locale;
import java.util.Scanner;

/**
 * PROJECT UTS ALGORITMA PEMROGRAMAN - TEKNIK ELEKTRO
 * Sistem Monitoring dan Analisis Budidaya Lobster Air Tawar Berbasis Menu
 *
 * Fitur:
 *  1. Monitoring suhu air kolam (perulangan + klasifikasi kondisi)
 *  2. Konsumsi energi peralatan listrik kolam (aerator, pompa, heater, lampu)
 *  3. Perhitungan kebutuhan pakan harian
 *  4. Informasi program
 *  5. Keluar
 */
public class BudidayaLobster {

    // ===================== KONSTANTA =====================
    static final double SUHU_DINGIN_MAX  = 24.0;  // < 24 C      -> Dingin
    static final double SUHU_NORMAL_MAX  = 30.0;  // 24 - 30 C   -> Normal
    static final double SUHU_WASPADA_MAX = 32.0;  // > 30 - 32 C -> Waspada, > 32 -> Kritis
    static final int    MAX_DATA_SUHU    = 24;    // maksimal 24 data (1 hari, tiap jam)
    static final int    MAX_PERALATAN    = 10;
    static final double TARIF_LISTRIK    = 1444.70; // Rp per kWh
    static final double HARGA_PAKAN      = 25000.0; // Rp per kg
    static final int    HARI_PER_BULAN   = 30;

    static Scanner input = new Scanner(System.in);

    // ===================== MAIN =====================
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);   // desimal memakai titik
        input.useLocale(Locale.US);

        int pilihan;
        do {
            tampilMenu();
            pilihan = bacaInt("Pilih menu (1-5): ", 1, 5);

            switch (pilihan) {
                case 1:
                    monitoringSuhu();
                    jeda();
                    break;
                case 2:
                    konsumsiEnergi();
                    jeda();
                    break;
                case 3:
                    kebutuhanPakan();
                    jeda();
                    break;
                case 4:
                    infoProgram();
                    jeda();
                    break;
                case 5:
                    System.out.println("\nTerima kasih. Program selesai.");
                    break;
            }
        } while (pilihan != 5);
    }

    // ===================== TAMPILAN =====================
    static void tampilMenu() {
        System.out.println("\n==========================================");
        System.out.println("   SISTEM BUDIDAYA LOBSTER AIR TAWAR");
        System.out.println("==========================================");
        System.out.println("1. Monitoring suhu air kolam");
        System.out.println("2. Hitung konsumsi energi & biaya listrik");
        System.out.println("3. Hitung kebutuhan pakan harian");
        System.out.println("4. Informasi program");
        System.out.println("5. Keluar");
        System.out.println("------------------------------------------");
    }

    static void jeda() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        if (input.hasNextLine()) input.nextLine();
    }

    // ===================== FITUR 1: MONITORING SUHU =====================
    static void monitoringSuhu() {
        System.out.println("\n--- MONITORING SUHU AIR KOLAM ---");
        int n = bacaInt("Jumlah data pengukuran (1-" + MAX_DATA_SUHU + "): ", 1, MAX_DATA_SUHU);

        double total = 0, min = 0, max = 0;
        int dingin = 0, normal = 0, waspada = 0, kritis = 0;

        for (int i = 1; i <= n; i++) {
            double suhu = bacaDouble("Suhu ke-" + i + " (0-50 C): ", 0, 50);
            total += suhu;

            if (i == 1) { min = suhu; max = suhu; }
            if (suhu < min) min = suhu;
            if (suhu > max) max = suhu;

            String status;
            if (suhu < SUHU_DINGIN_MAX) {
                status = "DINGIN"; dingin++;
            } else if (suhu <= SUHU_NORMAL_MAX) {
                status = "NORMAL"; normal++;
            } else if (suhu <= SUHU_WASPADA_MAX) {
                status = "WASPADA"; waspada++;
            } else {
                status = "KRITIS"; kritis++;
            }
            System.out.println("   -> Status: " + status);
        }

        double rata = total / n;
        System.out.println("\n===== HASIL ANALISIS SUHU =====");
        System.out.printf("Suhu minimum   : %.2f C%n", min);
        System.out.printf("Suhu maksimum  : %.2f C%n", max);
        System.out.printf("Suhu rata-rata : %.2f C%n", rata);
        System.out.println("Jumlah data Dingin  : " + dingin);
        System.out.println("Jumlah data Normal  : " + normal);
        System.out.println("Jumlah data Waspada : " + waspada);
        System.out.println("Jumlah data Kritis  : " + kritis);

        System.out.print("Rekomendasi    : ");
        if (kritis > 0) {
            System.out.println("Suhu KRITIS! Segera ganti sebagian air, tambah aerator, dan beri peneduh.");
        } else if (waspada > 0) {
            System.out.println("Suhu WASPADA. Tingkatkan aerasi dan pantau kolam lebih sering.");
        } else if (dingin > 0) {
            System.out.println("Suhu DINGIN. Nyalakan heater agar nafsu makan lobster tidak turun.");
        } else {
            System.out.println("Suhu kolam NORMAL. Kondisi ideal untuk pertumbuhan lobster.");
        }
    }

    // ===================== FITUR 2: KONSUMSI ENERGI =====================
    static void konsumsiEnergi() {
        System.out.println("\n--- KONSUMSI ENERGI PERALATAN KOLAM ---");
        int n = bacaInt("Jumlah peralatan listrik (1-" + MAX_PERALATAN + "): ", 1, MAX_PERALATAN);

        double totalKwh = 0, kwhTerbesar = -1;
        String namaTerbesar = "";

        for (int i = 1; i <= n; i++) {
            System.out.println("\nPeralatan ke-" + i);
            String nama = bacaNama("Nama peralatan (contoh: aerator): ");
            double daya = bacaDouble("Daya (Watt, >0): ", 0.0001, 10000);
            double jam  = bacaDouble("Lama pemakaian per hari (jam, 0-24): ", 0, 24);

            double kwh = (daya * jam) / 1000.0;   // E = P x t (kWh)
            totalKwh += kwh;
            System.out.printf("   -> Energi %s = %.3f kWh/hari%n", nama, kwh);

            if (kwh > kwhTerbesar) {
                kwhTerbesar = kwh;
                namaTerbesar = nama;
            }
        }

        double biayaHari  = totalKwh * TARIF_LISTRIK;
        double biayaBulan = biayaHari * HARI_PER_BULAN;

        System.out.println("\n===== HASIL ANALISIS ENERGI =====");
        System.out.printf("Total energi per hari  : %.3f kWh%n", totalKwh);
        System.out.printf("Total energi per bulan : %.3f kWh%n", totalKwh * HARI_PER_BULAN);
        System.out.printf("Biaya listrik per hari : Rp %,.0f%n", biayaHari);
        System.out.printf("Biaya listrik per bulan: Rp %,.0f (tarif Rp %.2f/kWh)%n", biayaBulan, TARIF_LISTRIK);
        System.out.printf("Konsumsi terbesar      : %s (%.3f kWh/hari)%n", namaTerbesar, kwhTerbesar);

        System.out.print("Kategori konsumsi      : ");
        if (totalKwh < 2) {
            System.out.println("RENDAH");
        } else if (totalKwh <= 5) {
            System.out.println("SEDANG");
        } else {
            System.out.println("TINGGI - pertimbangkan efisiensi peralatan.");
        }
    }

    // ===================== FITUR 3: KEBUTUHAN PAKAN =====================
    static void kebutuhanPakan() {
        System.out.println("\n--- KEBUTUHAN PAKAN HARIAN ---");
        int jumlah     = bacaInt("Jumlah lobster (1-10000 ekor): ", 1, 10000);
        double berat   = bacaDouble("Berat rata-rata per ekor (gram, 1-500): ", 1, 500);
        double persen  = bacaDouble("Persentase pakan dari bobot tubuh (1-10 %): ", 1, 10);

        double biomassaKg = (jumlah * berat) / 1000.0;
        double pakanKg    = biomassaKg * persen / 100.0;
        double biayaHari  = pakanKg * HARGA_PAKAN;

        String fase;
        if (berat < 20) {
            fase = "Juvenil";
        } else if (berat <= 80) {
            fase = "Remaja (pembesaran)";
        } else {
            fase = "Dewasa (siap panen)";
        }

        System.out.println("\n===== HASIL PERHITUNGAN PAKAN =====");
        System.out.println("Fase pertumbuhan       : " + fase);
        System.out.printf("Total biomassa         : %.2f kg%n", biomassaKg);
        System.out.printf("Kebutuhan pakan/hari   : %.3f kg%n", pakanKg);
        System.out.printf("Kebutuhan pakan/bulan  : %.2f kg%n", pakanKg * HARI_PER_BULAN);
        System.out.printf("Biaya pakan per hari   : Rp %,.0f%n", biayaHari);
        System.out.printf("Biaya pakan per bulan  : Rp %,.0f%n", biayaHari * HARI_PER_BULAN);
        System.out.println("Saran: bagi pakan menjadi 2 kali pemberian (pagi dan sore).");
    }

    // ===================== FITUR 4: INFORMASI =====================
    static void infoProgram() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Program : Sistem Budidaya Lobster Air Tawar (Java)");
        System.out.println("Batas suhu: Dingin < 24 C | Normal 24-30 C | Waspada >30-32 C | Kritis > 32 C");
        System.out.printf("Tarif listrik: Rp %.2f/kWh | Harga pakan: Rp %,.0f/kg%n", TARIF_LISTRIK, HARGA_PAKAN);
        System.out.println("Rumus   : E (kWh) = P (W) x t (jam) / 1000");
        System.out.println("          Pakan (kg) = Jumlah x Berat(g)/1000 x Persentase/100");
    }

    // ===================== FUNGSI VALIDASI INPUT =====================
    // Membaca bilangan bulat dalam rentang [min, max]; ulangi jika tidak valid
    static int bacaInt(String pesan, int min, int max) {
        while (true) {
            System.out.print(pesan);
            if (!input.hasNext()) { keluarPaksa(); }
            if (input.hasNextInt()) {
                int nilai = input.nextInt();
                input.nextLine();
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("Error: nilai harus antara " + min + " dan " + max + ".");
            } else {
                input.next();
                input.nextLine();
                System.out.println("Error: masukkan bilangan bulat yang valid.");
            }
        }
    }

    // Membaca bilangan desimal dalam rentang [min, max]; negatif/di luar batas ditolak
    static double bacaDouble(String pesan, double min, double max) {
        while (true) {
            System.out.print(pesan);
            if (!input.hasNext()) { keluarPaksa(); }
            if (input.hasNextDouble()) {
                double nilai = input.nextDouble();
                input.nextLine();
                if (nilai >= min && nilai <= max) {
                    return nilai;
                }
                System.out.println("Error: nilai harus antara " + min + " dan " + max + ".");
            } else {
                input.next();
                input.nextLine();
                System.out.println("Error: masukkan angka yang valid (gunakan titik untuk desimal).");
            }
        }
    }

    static String bacaNama(String pesan) {
        while (true) {
            System.out.print(pesan);
            if (!input.hasNextLine()) { keluarPaksa(); }
            String nama = input.nextLine().trim();
            if (!nama.isEmpty()) {
                return nama;
            }
            System.out.println("Error: nama tidak boleh kosong.");
        }
    }

    static void keluarPaksa() {
        System.out.println("\nInput berakhir. Program ditutup.");
        System.exit(0);
    }
}