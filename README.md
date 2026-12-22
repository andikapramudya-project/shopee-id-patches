# Shopee ID patches

Kumpulan patch ramping untuk **Shopee Indonesia** (`com.shopee.id`), dipakai
dengan [Morphe](https://github.com/MorpheApp). Repo ini adalah versi ringkas
(fork) dari [toidicakhia/morphe-app-patches](https://github.com/toidicakhia/morphe-app-patches),
hanya berisi dua patch:

- **Remove ads** — menyembunyikan kartu iklan bersponsor dan slot iklan di
  Shopee Live pada beranda, serta mematikan penyegaran iklan live. Tujuannya
  mengurangi gangguan (pop-up, reels, iklan) agar lebih fokus berbelanja.
- **MicroG-RE support** — mengarahkan Google Play Services ke MicroG supaya
  Google Sign-In tetap jalan di HP tanpa Google Play Services (ROM tanpa
  GApps / de-Googled). **Hanya berguna** jika HP-mu tidak punya layanan Google
  resmi; di HP normal patch ini tidak perlu dan bisa menimbulkan masalah.

Patch untuk aplikasi lain, serta patch yang melewati pengaman Shopee
(SSL pinning, deteksi root) dan bot koin/Farm, sengaja **tidak** disertakan.

## Versi yang didukung

| Aplikasi | Paket | Versi | Version code |
|----------|-------|-------|--------------|
| Shopee Indonesia | `com.shopee.id` | 3.87.12 | 38712 | (APK tunggal)

Fingerprint-nya diambil dari Shopee Vietnam 3.87.12 (versi yang sama), jadi
kemungkinan besar cocok, tetapi sebaiknya diverifikasi terhadap APK Indonesia.

## Cara membuat bundle patch (`.mpp`) lewat GitHub Actions

1. Buka tab **Actions** di repo ini.
2. Pilih workflow **Dev build** lalu klik **Run workflow**.
3. Setelah selesai, bundle `patches-<versi>.mpp` tersedia sebagai aset di
   **Releases** (prerelease), beserta tautan sumber untuk Morphe Manager.

## Cara memakai bundle

1. Pasang **Morphe Manager** di HP.
2. Tambahkan sumber patch ini (tautan dari halaman release), lalu pilih APK
   Shopee Indonesia 3.87.12 (`com.shopee.id`).
3. Pilih patch **Remove ads** (dan **MicroG-RE support** jika HP-mu tanpa
   Google Play Services), lalu patch dan pasang hasilnya.

## Catatan penting

- Ini membuat Shopee versi tidak resmi yang ditandatangani ulang. Memodifikasi
  aplikasi bisa melanggar ketentuan Shopee dan berisiko bagi akun; pembaruan
  juga tidak datang lewat Play Store. Gunakan dengan tanggung jawab sendiri.
- Untuk penggunaan pribadi dan pembelajaran.

## Lisensi & kredit

Patch asli dibuat oleh [toidicakhia](https://github.com/toidicakhia/morphe-app-patches).
Repo ini mempertahankan lisensi aslinya: **GPL-3.0 + AGPL-3.0-or-later**
(lihat `LICENSE`, `LICENSES/`, dan `NOTICE`).
