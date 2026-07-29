package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 4)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class jg extends sg {
    /* JADX WARN: Illegal instructions before constructor call */
    public jg(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) hg.a());
        t08.checkNotNullExpressionValue(systemService, "context.getSystemService…ctionManager::class.java)");
        super(ig.a(systemService));
    }
}
