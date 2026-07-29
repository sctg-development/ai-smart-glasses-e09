package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes5.dex */
public final class x0g {
    public static final void withAnalyticsForTest(@kya FirebaseAnalytics firebaseAnalytics, @kya dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(firebaseAnalytics, "analytics");
        t08.checkNotNullParameter(dm6Var, "block");
        synchronized (yn.getLOCK()) {
            FirebaseAnalytics analytics = yn.getANALYTICS();
            yn.setANALYTICS(firebaseAnalytics);
            try {
                dm6Var.invoke();
                yn.setANALYTICS(analytics);
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                yn.setANALYTICS(analytics);
                throw th;
            }
        }
    }
}
