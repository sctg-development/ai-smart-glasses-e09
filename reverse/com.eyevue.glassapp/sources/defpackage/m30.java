package defpackage;

import android.adservices.appsetid.AppSetIdManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 9)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class m30 extends v30 {
    /* JADX WARN: Illegal instructions before constructor call */
    public m30(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        AppSetIdManager appSetIdManager = AppSetIdManager.get(context);
        t08.checkNotNullExpressionValue(appSetIdManager, "get(context)");
        super(appSetIdManager);
    }
}
