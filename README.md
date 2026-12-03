# 2609076023_BasirDharmaKusuma_ProjectUTS_SistemBudidayaLobster
Sistem Budidaya Lobster

# 🦞 Sistem Budidaya Lobster Air Tawar Berbasis Menu (Java)

**Project UTS Algoritma Pemrograman**  
Program Studi Teknik Elektro

Program aplikasi berbasis console menggunakan bahasa Java untuk membantu pembudidaya lobster air tawar dalam memantau suhu kolam, menghitung konsumsi energi listrik, serta menentukan kebutuhan pakan harian.

---

## 📌 1. Latar Belakang

Lobster air tawar (*Cherax quadricarinatus*) banyak dibudidayakan karena nilai jualnya tinggi dan perawatannya relatif mudah. Kualitas hidup lobster sangat dipengaruhi oleh suhu air kolam. Suhu yang terlalu rendah dapat menurunkan nafsu makan, sedangkan suhu yang terlalu tinggi dapat menurunkan kadar oksigen terlarut dan berisiko menyebabkan kematian massal.

Kolam budidaya modern menggunakan berbagai peralatan listrik seperti aerator, pompa sirkulasi, heater, dan lampu. Peralatan tersebut bekerja selama berjam-jam setiap hari sehingga konsumsi energi dan biaya listrik perlu diperhitungkan. Selain itu, pakan merupakan salah satu komponen biaya terbesar dalam budidaya, sehingga jumlah pemberiannya perlu disesuaikan dengan bobot tubuh lobster.

Pencatatan dan perhitungan secara manual membutuhkan waktu serta berisiko menimbulkan kesalahan. Oleh karena itu, dibuat program berbasis menu yang memiliki tiga fungsi utama:

1. Mengklasifikasikan kondisi suhu air kolam.
2. Menghitung konsumsi energi listrik (kWh) dan biaya penggunaannya.
3. Menghitung kebutuhan pakan harian berdasarkan bobot tubuh lobster.

Program ini menerapkan konsep algoritma, flowchart, input-output, operator, percabangan, perulangan, dan validasi input.

---

## 🎯 2. Studi Kasus

Seorang pembudidaya memiliki satu kolam yang berisi **500 ekor lobster** dengan bobot rata-rata **30 gram**. Pembudidaya ingin mengetahui beberapa informasi berikut:

- Kondisi suhu kolam berdasarkan beberapa kali pengukuran dalam sehari.
- Konsumsi energi dan biaya listrik harian serta bulanan untuk aerator dan pompa.
- Jumlah kebutuhan pakan harian berdasarkan persentase 3% dari total bobot tubuh lobster.

### 2.1 Ketentuan Parameter

| Parameter | Nilai |
|---|---:|
| Suhu Dingin | < 24 °C |
| Suhu Normal | 24–30 °C |
| Suhu Waspada | > 30–32 °C |
| Suhu Kritis | > 32 °C |
| Tarif listrik | Rp1.444,70/kWh |
| Harga pakan | Rp25.000/kg |
| Hari per bulan | 30 hari |

### 2.2 Hasil Program untuk Studi Kasus

| No. | Data Masukan | Hasil Program |
|:---:|---|---|
| 1 | Suhu: 25, 31, 33 °C | Min: 25,00 °C; Maks: 33,00 °C; Rata-rata: 29,67 °C; Status: **KRITIS** |
| 2 | Aerator: 40 W × 24 jam; Pompa: 100 W × 12 jam | Energi: 2,16 kWh/hari; Biaya: Rp3.121/hari; Rp93.617/bulan; Kategori: **SEDANG** |
| 3 | 500 ekor × 30 gram × 3% | Biomassa: 15 kg; Pakan: 0,45 kg/hari; Biaya: Rp11.250/hari; Fase: **Remaja** |

---

## ⚙️ 3. Algoritma

### 3.1 Rumus Perhitungan

| Perhitungan | Rumus |
|---|---|
| Energi listrik | E (kWh) = P (W) × t (jam) / 1000 |
| Biaya listrik | Biaya = E × Tarif |
| Rata-rata suhu | Rata-rata = Total Suhu / n |
| Biomassa | Biomassa (kg) = Jumlah × Berat (g) / 1000 |
| Kebutuhan pakan | Pakan (kg) = Biomassa × Persentase / 100 |

### 3.2 Algoritma Program Utama

1. Mulai.
2. Tampilkan menu utama:
   - 1. Monitoring Suhu
   - 2. Energi dan Biaya Listrik
   - 3. Kebutuhan Pakan
   - 4. Informasi Program
   - 5. Keluar
3. Baca pilihan menu.
4. Jika pilihan bukan 1 sampai 5, tampilkan pesan kesalahan dan kembali ke menu utama.
5. Jika pilihan = 5, tampilkan pesan selesai dan akhiri program.
6. Jika pilihan = 1, jalankan Algoritma Monitoring Suhu.
7. Jika pilihan = 2, jalankan Algoritma Konsumsi Energi.
8. Jika pilihan = 3, jalankan Algoritma Kebutuhan Pakan.
9. Jika pilihan = 4, tampilkan informasi program.
10. Tunggu pengguna menekan Enter, kemudian kembali ke menu utama.
11. Selesai.

### 3.3 Algoritma Monitoring Suhu (Menu 1)

1. Mulai.
2. Baca jumlah data suhu `n` (1–24). Jika di luar batas, tampilkan pesan kesalahan dan ulangi input.
3. Inisialisasi `total = 0`, `i = 1`, serta penghitung kategori `dingin`, `normal`, `waspada`, dan `kritis` = 0.
4. Jika `i > n`, lanjutkan ke perhitungan rata-rata.
5. Baca suhu ke-i (0–50 °C). Jika tidak valid, tampilkan pesan kesalahan dan ulangi input.
6. Hitung `total = total + suhu`, kemudian perbarui suhu minimum dan maksimum.
7. Klasifikasikan suhu:
   - Jika suhu < 24, status Dingin.
   - Jika suhu ≤ 30, status Normal.
   - Jika suhu ≤ 32, status Waspada.
   - Selain itu, status Kritis.
8. Tambahkan penghitung sesuai kategori suhu.
9. Hitung `i = i + 1`, kemudian kembali ke langkah 4.
10. Hitung rata-rata = total / n.
11. Tampilkan suhu minimum, maksimum, rata-rata, dan jumlah data setiap kategori.
12. Tampilkan rekomendasi:
    - Jika kritis > 0, ganti air dan tambah aerasi.
    - Jika tidak dan waspada > 0, tingkatkan aerasi.
    - Jika tidak dan dingin > 0, nyalakan heater.
    - Selain itu, kondisi normal.
13. Selesai.

### 3.4 Algoritma Konsumsi Energi (Menu 2)

1. Mulai.
2. Baca jumlah peralatan `n` (1–10). Jika di luar batas, tampilkan pesan kesalahan dan ulangi input.
3. Inisialisasi `totalKwh = 0`, `kwhTerbesar = 0`, dan `i = 1`.
4. Jika `i > n`, lanjutkan ke perhitungan biaya.
5. Baca nama peralatan (tidak boleh kosong).
6. Baca daya dalam Watt (harus lebih dari 0) dan lama pemakaian per hari (0–24 jam).
7. Hitung `kwh = daya × jam / 1000`, kemudian tambahkan ke `totalKwh`.
8. Jika kWh lebih besar dari `kwhTerbesar`, simpan nama dan nilai konsumsi peralatan tersebut.
9. Tampilkan energi peralatan.
10. Hitung `i = i + 1`, kemudian kembali ke langkah 4.
11. Hitung biaya per hari = totalKwh × tarif listrik.
12. Hitung biaya per bulan = biaya per hari × 30.
13. Tampilkan total energi, biaya listrik, dan peralatan dengan konsumsi terbesar.
14. Tentukan kategori konsumsi energi:
    - Total kWh < 2: Rendah.
    - Total kWh ≤ 5: Sedang.
    - Selain itu: Tinggi.
15. Selesai.

### 3.5 Algoritma Kebutuhan Pakan (Menu 3)

1. Mulai.
2. Baca jumlah lobster (1–10.000 ekor), berat rata-rata (1–500 gram), dan persentase pakan (1–10%).
3. Jika input tidak valid, tampilkan pesan kesalahan dan ulangi input.
4. Hitung biomassa (kg) = jumlah × berat / 1000.
5. Hitung kebutuhan pakan (kg) = biomassa × persentase / 100.
6. Hitung biaya pakan per hari = kebutuhan pakan × harga pakan.
7. Tentukan fase pertumbuhan:
   - Berat < 20 gram: Juvenil.
   - Berat ≤ 80 gram: Remaja.
   - Selain itu: Dewasa.
8. Hitung biaya pakan per bulan = biaya pakan per hari × 30.
9. Tampilkan fase pertumbuhan, biomassa, kebutuhan pakan, serta biaya pakan harian dan bulanan.
10. Selesai.

---
<img width="824" height="520" alt="image" src="https://github.com/user-attachments/assets/36e5d9ea-cea0-4daf-ad93-b01b5921403b" />
