package defpackage;

import android.adservices.adselection.AdSelectionManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 9)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class gg extends sg {
    /* JADX WARN: Illegal instructions before constructor call */
    public gg(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        AdSelectionManager adSelectionManager = AdSelectionManager.get(context);
        t08.checkNotNullExpressionValue(adSelectionManager, "get(context)");
        super(adSelectionManager);
    }
}
