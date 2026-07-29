package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 5)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class wy9 extends ez9 {
    /* JADX WARN: Illegal instructions before constructor call */
    public wy9(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) uy9.a());
        t08.checkNotNullExpressionValue(systemService, "context.getSystemService…ementManager::class.java)");
        super(vy9.a(systemService));
    }
}
