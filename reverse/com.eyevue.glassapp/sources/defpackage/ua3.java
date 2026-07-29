package defpackage;

import android.adservices.customaudience.CustomAudienceManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 9)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class ua3 extends yb3 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ua3(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        CustomAudienceManager customAudienceManager = CustomAudienceManager.get(context);
        t08.checkNotNullExpressionValue(customAudienceManager, "get(context)");
        super(customAudienceManager);
    }
}
