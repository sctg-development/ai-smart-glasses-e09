package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: loaded from: classes5.dex */
public final class mm5 {
    @dza
    public static final FirebaseCrashlytics getCrashlytics(@dza fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        t08.checkNotNullExpressionValue(firebaseCrashlytics, "getInstance(...)");
        return firebaseCrashlytics;
    }

    public static final void recordException(@dza FirebaseCrashlytics firebaseCrashlytics, @dza Throwable th, @dza gm6<? super ve8, u1h> gm6Var) {
        t08.checkNotNullParameter(firebaseCrashlytics, "<this>");
        t08.checkNotNullParameter(th, "throwable");
        t08.checkNotNullParameter(gm6Var, "init");
        ve8 ve8Var = new ve8();
        gm6Var.invoke(ve8Var);
        firebaseCrashlytics.recordException(th, ve8Var.build$com_google_firebase_firebase_crashlytics());
    }

    public static final void setCustomKeys(@dza FirebaseCrashlytics firebaseCrashlytics, @dza gm6<? super ve8, u1h> gm6Var) {
        t08.checkNotNullParameter(firebaseCrashlytics, "<this>");
        t08.checkNotNullParameter(gm6Var, "init");
        ve8 ve8Var = new ve8();
        gm6Var.invoke(ve8Var);
        firebaseCrashlytics.setCustomKeys(ve8Var.build$com_google_firebase_firebase_crashlytics());
    }
}
