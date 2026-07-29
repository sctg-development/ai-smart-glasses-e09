package defpackage;

import android.adservices.adid.AdIdManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 9)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class bf extends kf {
    /* JADX WARN: Illegal instructions before constructor call */
    public bf(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        AdIdManager adIdManager = AdIdManager.get(context);
        t08.checkNotNullExpressionValue(adIdManager, "get(context)");
        super(adIdManager);
    }
}
