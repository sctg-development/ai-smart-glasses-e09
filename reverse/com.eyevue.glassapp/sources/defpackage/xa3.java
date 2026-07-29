package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 4)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class xa3 extends yb3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public xa3(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) va3.a());
        t08.checkNotNullExpressionValue(systemService, "context.getSystemService…ger::class.java\n        )");
        super(wa3.a(systemService));
    }
}
