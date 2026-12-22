package me.toidicakhia.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    // Shopee Indonesia 3.87.12 (version code 38712), a single universal APK
    // (~187 MB, V1+V2 signed, Android 6.0+). Retargeted from the upstream
    // Shopee Vietnam (com.shopee.vn) compatibility; same version, so the
    // fingerprints most likely match, but verify them against this Indonesia
    // APK before relying on them.
    //
    // `signatures` is intentionally left unset, so the patcher does not pin the
    // signing certificate. To pin it, run
    //   apksigner verify --print-certs shopee-id-3.87.12.apk
    // and add, for example:
    //   signatures = setOf("<sha-256 of the signing certificate>"),
    val SHOPEE_COMPATIBILITY = Compatibility(
        name = "Shopee",
        packageName = "com.shopee.id",
        description = "Shopee Indonesia shopping app.",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFC3810,
        targets = listOf(
            AppTarget(
                version = "3.87.12",
                versionCode = 38712,
                minSdk = 23,
            ),
        ),
    )
}
