package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.a;

/* JADX INFO: loaded from: classes5.dex */
public final class yn {

    @k1b
    public static volatile FirebaseAnalytics a;

    @dza
    public static final Object b = new Object();

    @l1b
    public static final FirebaseAnalytics getANALYTICS() {
        return a;
    }

    @dza
    public static final FirebaseAnalytics getAnalytics(@kya fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        if (a == null) {
            synchronized (b) {
                try {
                    if (a == null) {
                        a = FirebaseAnalytics.getInstance(vn5.getApp(fl5.a).getApplicationContext());
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        FirebaseAnalytics firebaseAnalytics = a;
        t08.checkNotNull(firebaseAnalytics);
        return firebaseAnalytics;
    }

    @dza
    public static final Object getLOCK() {
        return b;
    }

    public static final void logEvent(@kya FirebaseAnalytics firebaseAnalytics, @kya String str, @kya gm6<? super bzb, u1h> gm6Var) {
        t08.checkNotNullParameter(firebaseAnalytics, "<this>");
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(gm6Var, "block");
        bzb bzbVar = new bzb();
        gm6Var.invoke(bzbVar);
        firebaseAnalytics.logEvent(str, bzbVar.getBundle());
    }

    public static final void setANALYTICS(@k1b FirebaseAnalytics firebaseAnalytics) {
        a = firebaseAnalytics;
    }

    public static final void setConsent(@kya FirebaseAnalytics firebaseAnalytics, @kya gm6<? super a, u1h> gm6Var) {
        t08.checkNotNullParameter(firebaseAnalytics, "<this>");
        t08.checkNotNullParameter(gm6Var, "block");
        a aVar = new a();
        gm6Var.invoke(aVar);
        firebaseAnalytics.setConsent(aVar.asMap());
    }
}
