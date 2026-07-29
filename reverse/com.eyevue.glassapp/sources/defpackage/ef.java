package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 4)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class ef extends kf {
    /* JADX WARN: Illegal instructions before constructor call */
    public ef(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) cf.a());
        t08.checkNotNullExpressionValue(systemService, "context.getSystemService….AdIdManager::class.java)");
        super(df.a(systemService));
    }
}
