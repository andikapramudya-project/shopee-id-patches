<h1 align="center">Shopee ID Patches</h1>

<p align="center">Patch ringan untuk <b>Shopee Indonesia</b>: lebih sedikit iklan, lebih sedikit pelacakan. Kompatibel dengan Morphe.</p>

<p align="center">
  <a href="https://github.com/andikapramudya-project/shopee-id-patches/releases"><img alt="Rilis" src="https://img.shields.io/github/v/release/andikapramudya-project/shopee-id-patches?include_prereleases&style=flat-square&label=rilis&color=ee4d2d" /></a>
  <a href="https://github.com/andikapramudya-project/shopee-id-patches/actions/workflows/dev-build.yml"><img alt="Build" src="https://img.shields.io/github/actions/workflow/status/andikapramudya-project/shopee-id-patches/dev-build.yml?style=flat-square&label=build" /></a>
  <img alt="Target" src="https://img.shields.io/badge/Shopee%20ID-3.87.12-555?style=flat-square" />
  <img alt="Lisensi" src="https://img.shields.io/badge/lisensi-GPL--3.0%20%2B%20AGPL--3.0-2563eb?style=flat-square" />
</p>

<p align="center">
  <a href="#unduh">Unduh</a> ·
  <a href="#daftar-patch">Daftar patch</a> ·
  <a href="#cara-pasang">Cara pasang</a> ·
  <a href="#build">Build</a> ·
  <a href="#catatan-penting">Catatan</a> ·
  <a href="#kredit-dan-lisensi">Kredit</a>
</p>

---

## Unduh

| Berkas | Versi | Keterangan |
| --- | --- | --- |
| [**patches-1.0.1-dev.2.mpp**](https://github.com/andikapramudya-project/shopee-id-patches/raw/main/dist/patches-1.0.1-dev.2.mpp) | 1.0.1-dev.2 (prerelease) | Bundle patch siap impor |
| [SHA256SUMS.txt](dist/SHA256SUMS.txt) | | Untuk memeriksa keutuhan unduhan |

Versi lain tersedia di [Releases](https://github.com/andikapramudya-project/shopee-id-patches/releases).

## Daftar patch

| Patch | Fungsi | Bawaan |
| --- | --- | :---: |
| **Remove ads** | Menyembunyikan kartu produk bersponsor dan slot iklan Shopee Live di beranda, serta mematikan penyegaran iklan live. | Aktif |
| **Disable analytics / telemetry** | Mematikan pencatatan ShopeeTracker, EventLogger, AppsFlyer, dan Firebase Analytics, termasuk flag pengumpulan data Firebase/Facebook di manifest. | Aktif |
| **Disable app update prompt** | Menghilangkan permintaan update di dalam aplikasi. Kamu juga tidak diberi tahu saat ada versi baru. | Aktif |
| **Fix Facebook login** | Memaksa login Facebook lewat web view agar tetap jalan setelah APK ditandatangani ulang. | Aktif |
| **MicroG-RE support** | Mengarahkan Google Play Services ke MicroG agar Google Sign-In jalan di HP tanpa GApps. Di HP dengan layanan Google resmi, biarkan nonaktif. | Nonaktif |

## Versi yang didukung

| Aplikasi | Paket | Versi | Version code |
| --- | --- | --- | --- |
| Shopee Indonesia | `com.shopee.id` | 3.87.12 (APK tunggal) | 38712 |

> [!IMPORTANT]
> Fingerprint diambil dari Shopee Vietnam 3.87.12 (versi yang sama). Kemungkinan besar cocok dengan APK Indonesia, tetapi belum dijamin.

## Cara pasang

1. Pasang **Morphe Manager** di HP.
2. Unduh berkas `.mpp` di bagian [Unduh](#unduh), lalu impor ke Morphe Manager. Alternatifnya, tambahkan alamat repo ini sebagai sumber patch.
3. Pilih APK Shopee Indonesia 3.87.12.
4. Pilih patch yang diinginkan, lalu patch dan pasang hasilnya.

## Build

Bundle dibuat lewat GitHub Actions:

1. Buka tab **Actions**, pilih workflow **Dev build**, lalu **Run workflow**.
2. Hasilnya muncul di **Releases** sebagai prerelease, berisi `.mpp`, `patches-list.json`, dan `patches-bundle-dev.json`.

Berkas di `dist/`, `patches-list.json`, dan `patches-bundle.json` diperbarui manual setelah rilis baru.

## Catatan penting

- Hasil patch adalah Shopee tidak resmi yang ditandatangani ulang. Ini bisa melanggar ketentuan Shopee dan berisiko bagi akun. Pembaruan juga tidak datang lewat Play Store. Gunakan dengan tanggung jawab sendiri.
- Patch yang melewati pengaman Shopee (SSL pinning, deteksi root) dan bot koin/Farm sengaja tidak disertakan.
- Untuk penggunaan pribadi dan pembelajaran. Proyek ini tidak berafiliasi dengan Shopee maupun Morphe.

## Kredit dan lisensi

Repo ini adalah versi ringkas dari patch karya **toidicakhia**, yang juga memuat kode dan riset dari proyek sumber terbuka lain. Rincian atribusi ada di [NOTICE](NOTICE).

Lisensi: [GPL-3.0](LICENSE) dan [AGPL-3.0-or-later](LICENSES/AGPL-3.0-or-later.txt).
