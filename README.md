# Shopee ID patches

Kumpulan patch ramping untuk **Shopee Indonesia** (`com.shopee.id`), dipakai
dengan [Morphe](https://github.com/MorpheApp). Repo ini berisi lima patch:

- **Remove ads** — menyembunyikan kartu iklan bersponsor dan slot iklan di
  Shopee Live pada beranda, serta mematikan penyegaran iklan live. Tujuannya
  mengurangi gangguan (pop-up, reels, iklan) agar lebih fokus berbelanja.
- **MicroG-RE support** — mengarahkan Google Play Services ke MicroG supaya
  Google Sign-In tetap jalan di HP tanpa Google Play Services (ROM tanpa
  GApps / de-Googled). **Hanya berguna** jika HP-mu tidak punya layanan Google
  resmi; di HP normal patch ini tidak perlu dan bisa menimbulkan masalah.
- **Disable analytics / telemetry** — mematikan pencatatan ShopeeTracker,
  EventLogger, AppsFlyer, dan Firebase Analytics, serta flag pengumpulan data
  Firebase/Facebook di manifest.
- **Disable app update prompt** — menghilangkan permintaan update di dalam
  aplikasi. Konsekuensinya, kamu tidak diberi tahu saat ada versi baru.
- **Fix Facebook login** — memaksa login Facebook lewat web view supaya tetap
  jalan setelah APK ditandatangani ulang.

Patch lain, serta patch yang melewati pengaman Shopee
(SSL pinning, deteksi root) dan bot koin/Farm, sengaja **tidak** disertakan untuk publik.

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
3. Pilih patch yang diinginkan (misalnya **Remove ads**, dan **MicroG-RE support** jika HP-mu tanpa
   Google Play Services), lalu patch dan pasang hasilnya.

## Catatan penting

- Ini membuat Shopee versi tidak resmi yang ditandatangani ulang. Memodifikasi
  aplikasi bisa melanggar ketentuan Shopee dan berisiko bagi akun; pembaruan
  juga tidak datang lewat Play Store. Gunakan dengan tanggung jawab sendiri.
- Untuk penggunaan pribadi dan pembelajaran.
