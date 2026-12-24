package me.toidicakhia.patches.shopee

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

// Fingerprints for this slim build. They come from the upstream Shopee Vietnam
// 3.87.12 (version code 38712) sources. Shopee Indonesia is the same version,
// so they are expected to match, but they have not been verified against the
// Indonesia APK. Single-letter obfuscated names are the most likely to differ.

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

// --- Analytics, update prompt, Facebook login ---

val ShopeeInAppUpdateResolveFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/inappupdate/a;",
    name = "a",
    parameters = listOf(
        "Lcom/shopee/inappupdate/store/a;",
        "Lcom/shopee/inappupdate/store/model/Version;",
    ),
    returnType = "Lcom/shopee/inappupdate/store/model/UpdateType;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL),
)

val ShopeeLegacyInAppUpdateFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/commonbiz/baseutils/inappupdate/internal/a;", name = "c", parameters = emptyList(),
    returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeTrackerIsEnabledFingerprint = Fingerprint(definingClass = "Lcom/shopee/shopeetracker/ShopeeTracker;",
    name = "isEnabled", parameters = emptyList(), returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC))

val ShopeeEventLoggerLogActionFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "logAction",
    parameters = listOf("Lcom/shopee/shopeetracker/model/UserAction;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerLogRealtimeFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "logRealtimeUserBehaviorBuilder",
    parameters = listOf("Lcom/shopee/realtime/a;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerLogUserBehaviorFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "logUserBehaviorBuilder",
    parameters = listOf("Lcom/shopee/ubt/model/b;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerSyncActionFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "syncLogAction",
    parameters = listOf("Lcom/shopee/shopeetracker/model/UserAction;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerSyncDataListFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "syncLogDataByType",
    parameters = listOf("I", "Ljava/util/List;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerSyncDataStringFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "syncLogDataByType",
    parameters = listOf("I", "Ljava/lang/String;"),
    returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerSyncUserBehaviorFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "syncLogUserBehaviorBuilder",
    parameters = listOf("Lcom/shopee/ubt/model/b;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeEventLoggerValidateStrategyFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/shopeetracker/eventhandler/EventLogger;", name = "validateStrategy",
    parameters = listOf("I"), returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL))

val ShopeeAppsflyerStartFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/commonbiz/appsflyer/AppsflyerUtils;", name = "startAppsflyer",
    parameters = emptyList(), returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC))

val ShopeeAppsflyerEnabledFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/commonbiz/appsflyer/AppsflyerUtils;", name = "isEnabled",
    parameters = emptyList(), returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC))

val ShopeeAppsflyerSkippingFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/commonbiz/appsflyer/AppsflyerUtils;",
    name = "isSkippingAppsFlyerInit", parameters = emptyList(),
    returnType = "Z", accessFlags = listOf(AccessFlags.PUBLIC))

val ShopeeFirebaseLogEventFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;",
    name = "logEventSafely",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Landroid/os/Bundle;",
        "Ljava/util/Map;",
        "Z",
        "Ljava/lang/String;",
        "Ljava/lang/Long;",
    ),
    returnType = "V",
    accessFlags = listOf(AccessFlags.PRIVATE, AccessFlags.FINAL),
)

val ShopeeFirebaseLogLoginFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;",
    name = "logLoginEvent",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "J",
    ),
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
)

val ShopeeFirebaseLogSignUpFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;",
    name = "logSignUpEvent",
    parameters = listOf(
        "Landroid/content/Context;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "J",
    ),
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
)

val ShopeeFirebaseSendDeepLinkFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;",
    name = "sendDeepLinkData",
    parameters = listOf(
        "Landroid/content/Intent;",
        "Landroid/app/Activity;",
        "Lkotlin/jvm/functions/Function2;",
    ),
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
)

val ShopeeFirebaseTransferReferrerFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;", name = "transferReferrer",
    parameters = listOf("Landroid/content/Intent;", "Landroid/app/Activity;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC))

val ShopeeFirebaseCollectionToggleFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;",
    name = "setAnalyticsCollectionEnabled", parameters = listOf("Ljava/lang/Boolean;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC))

val ShopeeFirebaseAdPersonalizationFingerprint = Fingerprint(
    definingClass = "Lcom/shopee/app/biz/shopeecommonbiz/manager/FirebaseAnalyticManager;",
    name = "allowAdPersonalizationSignals", parameters = listOf("Ljava/lang/Boolean;"),
    returnType = "V", accessFlags = listOf(AccessFlags.PUBLIC))

/**
 * Facebook LoginClient.Request primary constructor
 * (com.facebook.login.LoginClient$Request in 3.87.12). Stores the supplied
 * LoginBehavior into the request; the Facebook login patch forces the
 * stored value to WEB_ONLY before the original iput runs.
 */
val ShopeeFacebookLoginRequestFingerprint = Fingerprint(
    definingClass = "Lcom/facebook/login/LoginClient\$Request;",
    name = "<init>",
    parameters = listOf(
        "Lcom/facebook/login/LoginBehavior;",
        "Ljava/util/Set;",
        "Lcom/facebook/login/DefaultAudience;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Lcom/facebook/login/LoginTargetApp;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        "Lcom/facebook/login/CodeChallengeMethod;",
    ),
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
)
