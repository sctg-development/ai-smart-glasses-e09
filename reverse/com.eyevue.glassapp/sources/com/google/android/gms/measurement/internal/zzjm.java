package com.google.android.gms.measurement.internal;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjm {
    public static final String[] zza = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", FirebaseAnalytics.c.a, FirebaseAnalytics.c.A, "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] zzb = {FirebaseAnalytics.c.a};
    public static final String[] zzc = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] zzd = {FirebaseAnalytics.c.D, FirebaseAnalytics.c.E, FirebaseAnalytics.c.b, FirebaseAnalytics.c.C, FirebaseAnalytics.c.c, FirebaseAnalytics.c.d, FirebaseAnalytics.c.f, FirebaseAnalytics.c.B, FirebaseAnalytics.c.F, FirebaseAnalytics.c.G, FirebaseAnalytics.c.H, FirebaseAnalytics.c.w, FirebaseAnalytics.c.x, FirebaseAnalytics.c.I, "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", FirebaseAnalytics.c.p, FirebaseAnalytics.c.y};

    public static String zza(String str) {
        return zzlt.zzc(str, zzc, zza);
    }

    public static String zzb(String str) {
        return zzlt.zzc(str, zza, zzc);
    }
}
