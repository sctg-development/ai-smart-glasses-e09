package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 5)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class nfg extends rfg {
    /* JADX WARN: Illegal instructions before constructor call */
    public nfg(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService((Class<Object>) jfg.a());
        t08.checkNotNullExpressionValue(systemService, "context.getSystemService…opicsManager::class.java)");
        super(kfg.a(systemService));
    }

    @Override // defpackage.rfg
    @dza
    public GetTopicsRequest convertRequest$ads_adservices_release(@dza ys6 ys6Var) {
        t08.checkNotNullParameter(ys6Var, "request");
        return dt6.a.convertRequestWithRecordObservation$ads_adservices_release(ys6Var);
    }
}
