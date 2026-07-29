package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.zzjo;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes5.dex */
public final class jci {
    public static final ml7 a = ml7.of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", FirebaseAnalytics.c.g, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final qk7 b = qk7.of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    public static final qk7 c = qk7.of("auto", "app", "am");
    public static final qk7 d = qk7.of("_r", "_dbg");
    public static final qk7 e = new qk7.a().add((Object[]) zzjo.zza).add((Object[]) zzjo.zzb).build();
    public static final qk7 f = qk7.of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    public static final /* synthetic */ int g = 0;

    public static boolean zza(String str) {
        return !c.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzb(String str, Bundle bundle) {
        if (b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        qk7 qk7Var = d;
        int size = qk7Var.size();
        int i = 0;
        while (i < size) {
            boolean zContainsKey = bundle.containsKey((String) qk7Var.get(i));
            i++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzc(String str) {
        return !a.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zzd(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals(AppMeasurement.FCM_ORIGIN) || str.equals(AppMeasurement.FIAM_ORIGIN);
        }
        if (e.contains(str2)) {
            return false;
        }
        qk7 qk7Var = f;
        int size = qk7Var.size();
        int i = 0;
        while (i < size) {
            boolean zMatches = str2.matches((String) qk7Var.get(i));
            i++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean zze(String str, String str2, Bundle bundle) {
        byte b2;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!zza(str) || bundle == null) {
            return false;
        }
        qk7 qk7Var = d;
        int size = qk7Var.size();
        int i = 0;
        while (i < size) {
            boolean zContainsKey = bundle.containsKey((String) qk7Var.get(i));
            i++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals(AppMeasurement.FIAM_ORIGIN)) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("fdl")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals(AppMeasurement.FCM_ORIGIN)) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (b2 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (b2 != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }
}
