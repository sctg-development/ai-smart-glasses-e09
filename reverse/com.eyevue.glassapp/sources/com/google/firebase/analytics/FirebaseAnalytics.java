package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import defpackage.be9;
import defpackage.cbi;
import defpackage.i9i;
import defpackage.ici;
import defpackage.kya;
import defpackage.l1b;
import defpackage.no3;
import defpackage.rn5;
import defpackage.su4;
import defpackage.tci;
import defpackage.x3f;
import defpackage.zmd;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics c;
    public final zzfb a;
    public ExecutorService b;

    public enum a {
        GRANTED,
        DENIED
    }

    public enum b {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public static class c {

        @kya
        public static final String A = "screen_view";

        @kya
        public static final String B = "remove_from_cart";

        @kya
        public static final String C = "add_shipping_info";

        @kya
        public static final String D = "purchase";

        @kya
        public static final String E = "refund";

        @kya
        public static final String F = "select_item";

        @kya
        public static final String G = "select_promotion";

        @kya
        public static final String H = "view_cart";

        @kya
        public static final String I = "view_promotion";

        @kya
        public static final String a = "ad_impression";

        @kya
        public static final String b = "add_payment_info";

        @kya
        public static final String c = "add_to_cart";

        @kya
        public static final String d = "add_to_wishlist";

        @kya
        public static final String e = "app_open";

        @kya
        public static final String f = "begin_checkout";

        @kya
        public static final String g = "campaign_details";

        @kya
        public static final String h = "generate_lead";

        @kya
        public static final String i = "join_group";

        @kya
        public static final String j = "level_end";

        @kya
        public static final String k = "level_start";

        @kya
        public static final String l = "level_up";

        @kya
        public static final String m = "login";

        @kya
        public static final String n = "post_score";

        @kya
        public static final String o = "search";

        @kya
        public static final String p = "select_content";

        @kya
        public static final String q = "share";

        @kya
        public static final String r = "sign_up";

        @kya
        public static final String s = "spend_virtual_currency";

        @kya
        public static final String t = "tutorial_begin";

        @kya
        public static final String u = "tutorial_complete";

        @kya
        public static final String v = "unlock_achievement";

        @kya
        public static final String w = "view_item";

        @kya
        public static final String x = "view_item_list";

        @kya
        public static final String y = "view_search_results";

        @kya
        public static final String z = "earn_virtual_currency";
    }

    public static class d {

        @kya
        public static final String A = "origin";

        @kya
        public static final String B = "price";

        @kya
        public static final String C = "quantity";

        @kya
        public static final String D = "score";

        @kya
        public static final String E = "shipping";

        @kya
        public static final String F = "transaction_id";

        @kya
        public static final String G = "search_term";

        @kya
        public static final String H = "success";

        @kya
        public static final String I = "tax";

        @kya
        public static final String J = "value";

        @kya
        public static final String K = "virtual_currency_name";

        @kya
        public static final String L = "campaign";

        @kya
        public static final String M = "source";

        @kya
        public static final String N = "medium";

        @kya
        public static final String O = "term";

        @kya
        public static final String P = "content";

        @kya
        public static final String Q = "aclid";

        @kya
        public static final String R = "cp1";

        @kya
        public static final String S = "campaign_id";

        @kya
        public static final String T = "source_platform";

        @kya
        public static final String U = "creative_format";

        @kya
        public static final String V = "marketing_tactic";

        @kya
        public static final String W = "item_brand";

        @kya
        public static final String X = "item_variant";

        @kya
        public static final String Y = "creative_name";

        @kya
        public static final String Z = "creative_slot";

        @kya
        public static final String a = "achievement_id";

        @kya
        public static final String a0 = "affiliation";

        @kya
        public static final String b = "ad_format";

        @kya
        public static final String b0 = "index";

        @kya
        public static final String c = "ad_platform";

        @kya
        public static final String c0 = "discount";

        @kya
        public static final String d = "ad_source";

        @kya
        public static final String d0 = "item_category2";

        @kya
        public static final String e = "ad_unit_name";

        @kya
        public static final String e0 = "item_category3";

        @kya
        public static final String f = "character";

        @kya
        public static final String f0 = "item_category4";

        @kya
        public static final String g = "travel_class";

        @kya
        public static final String g0 = "item_category5";

        @kya
        public static final String h = "content_type";

        @kya
        public static final String h0 = "item_list_id";

        @kya
        public static final String i = "currency";

        @kya
        public static final String i0 = "item_list_name";

        @kya
        public static final String j = "coupon";

        @kya
        public static final String j0 = "items";

        @kya
        public static final String k = "start_date";

        @kya
        public static final String k0 = "location_id";

        @kya
        public static final String l = "end_date";

        @kya
        public static final String l0 = "payment_type";

        @kya
        public static final String m = "extend_session";

        @kya
        public static final String m0 = "promotion_id";

        @kya
        public static final String n = "flight_number";

        @kya
        public static final String n0 = "promotion_name";

        @kya
        public static final String o = "group_id";

        @kya
        public static final String o0 = "screen_class";

        @kya
        public static final String p = "item_category";

        @kya
        public static final String p0 = "screen_name";

        @kya
        public static final String q = "item_id";

        @kya
        public static final String q0 = "shipping_tier";

        @kya
        public static final String r = "item_name";

        @kya
        public static final String s = "location";

        @kya
        public static final String t = "level";

        @kya
        public static final String u = "level_name";

        @kya
        public static final String v = "method";

        @kya
        public static final String w = "number_of_nights";

        @kya
        public static final String x = "number_of_passengers";

        @kya
        public static final String y = "number_of_rooms";

        @kya
        public static final String z = "destination";
    }

    public static class e {

        @kya
        public static final String a = "sign_up_method";

        @kya
        public static final String b = "allow_personalized_ads";
    }

    public FirebaseAnalytics(zzfb zzfbVar) {
        Preconditions.checkNotNull(zzfbVar);
        this.a = zzfbVar;
    }

    @kya
    @Keep
    @zmd(allOf = {"android.permission.INTERNET", no3.b, "android.permission.WAKE_LOCK"})
    public static FirebaseAnalytics getInstance(@kya Context context) {
        if (c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (c == null) {
                        c = new FirebaseAnalytics(zzfb.zza(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    @Keep
    @l1b
    public static zzlk getScionFrontendApiImplementation(Context context, @l1b Bundle bundle) {
        zzfb zzfbVarZza = zzfb.zza(context, bundle);
        if (zzfbVarZza == null) {
            return null;
        }
        return new tci(zzfbVarZza);
    }

    @su4({"this.executor"})
    private final ExecutorService zzb() {
        ExecutorService executorService;
        synchronized (FirebaseAnalytics.class) {
            try {
                if (this.b == null) {
                    this.b = new i9i(this, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                }
                executorService = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorService;
    }

    public final /* synthetic */ zzfb a() {
        return this.a;
    }

    @kya
    public Task<String> getAppInstanceId() {
        try {
            return Tasks.call(zzb(), new cbi(this));
        } catch (RuntimeException e2) {
            this.a.zzD(5, "Failed to schedule task for getAppInstanceId", null, null, null);
            return Tasks.forException(e2);
        }
    }

    @kya
    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) Tasks.await(rn5.getInstance().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @kya
    public Task<Long> getSessionId() {
        try {
            return Tasks.call(zzb(), new ici(this));
        } catch (RuntimeException e2) {
            this.a.zzD(5, "Failed to schedule task for getSessionId", null, null, null);
            return Tasks.forException(e2);
        }
    }

    public void logEvent(@kya @x3f(max = 40, min = 1) String str, @l1b Bundle bundle) {
        this.a.zzh(str, bundle);
    }

    public void resetAnalyticsData() {
        this.a.zzs();
    }

    public void setAnalyticsCollectionEnabled(boolean z) {
        this.a.zzq(Boolean.valueOf(z));
    }

    public void setConsent(@kya Map<b, a> map) {
        Bundle bundle = new Bundle();
        a aVar = map.get(b.AD_STORAGE);
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        a aVar2 = map.get(b.ANALYTICS_STORAGE);
        if (aVar2 != null) {
            int iOrdinal2 = aVar2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        a aVar3 = map.get(b.AD_USER_DATA);
        if (aVar3 != null) {
            int iOrdinal3 = aVar3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        a aVar4 = map.get(b.AD_PERSONALIZATION);
        if (aVar4 != null) {
            int iOrdinal4 = aVar4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.a.zzr(bundle);
    }

    @be9
    @Keep
    @Deprecated
    public void setCurrentScreen(@kya Activity activity, @l1b @x3f(max = 36, min = 1) String str, @l1b @x3f(max = 36, min = 1) String str2) {
        this.a.zzp(zzdf.zza(activity), str, str2);
    }

    public void setDefaultEventParameters(@l1b Bundle bundle) {
        if (bundle != null) {
            bundle = new Bundle(bundle);
        }
        this.a.zzL(bundle);
    }

    public void setSessionTimeoutDuration(long j) {
        this.a.zzt(j);
    }

    public void setUserId(@l1b String str) {
        this.a.zzo(str);
    }

    public void setUserProperty(@kya @x3f(max = 24, min = 1) String str, @l1b @x3f(max = 36) String str2) {
        this.a.zzk(null, str, str2, false);
    }
}
