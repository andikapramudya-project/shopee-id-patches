package me.toidicakhia.patches.shopee

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

// Fingerprints kept for this slim build: the three used by the Remove ads
// patch and the two used by the MicroG-RE support patch. They were verified
// against Shopee Vietnam 3.87.12 (version code 38712) upstream; Shopee
// Indonesia is the same version, so they most likely match, but should be
// re-verified against the Indonesia APK (the single-letter obfuscated names
// like class "d" / method "a" are the parts most likely to differ).

// --- Remove ads ---

val ShopeeHomeFeedTransformFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/home/js/handler/d;",
    name = "a",
    parameters = listOf(
        "Lorg/json/JSONArray;",
        "Lorg/json/JSONObject;",
        "Lorg/json/JSONObject;",
        "Z",
    ),
    returnType = "Lorg/json/JSONArray;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
)

val ShopeeLiveItemsFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/home/ui/home/native_home/ShopeeLiveMappingRules;", name = "getItems",
    parameters = listOf("Lorg/json/JSONObject;", "Lorg/json/JSONObject;"),
    returnType = "Lorg/json/JSONArray;", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeLiveAdsRefreshFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/home/ui/home/native_home/experiment/HomepageFeatureToggleManager;",
    name = "isHomepageRefreshLiveAdsEnable", parameters = emptyList(),
    returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

// --- MicroG-RE support ---

val ShopeeGooglePlayServicesCheckFingerprint = Fingerprint(
    definingClass = "Lcom/google/android/gms/common/GooglePlayServicesUtilLight;",
    name = "isGooglePlayServicesAvailable",
    parameters = listOf("Landroid/content/Context;", "I"),
    returnType = "I",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    strings = listOf(
        "GooglePlayServicesUtil",
        "com.google.android.gms",
    ),
)

val ShopeeGoogleSignatureVerifierFingerprint = Fingerprint(
    definingClass = "Lcom/google/android/gms/common/GoogleSignatureVerifier;",
    name = "zzb",
    parameters = listOf("Landroid/content/pm/PackageInfo;", "Z"),
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
    strings = listOf(
        "com.android.vending",
        "com.google.android.gms",
    ),
)
