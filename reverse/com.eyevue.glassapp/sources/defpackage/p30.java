package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 4)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class p30 extends v30 {
    /* JADX WARN: Illegal instructions before constructor call */
    public p30(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) n30.a());
        t08.checkNotNullExpressionValue(systemService, "context.getSystemService…SetIdManager::class.java)");
        super(o30.a(systemService));
    }
}
