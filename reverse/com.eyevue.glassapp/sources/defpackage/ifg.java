package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.TopicsManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 9)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class ifg extends rfg {
    /* JADX WARN: Illegal instructions before constructor call */
    public ifg(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        TopicsManager topicsManager = TopicsManager.get(context);
        t08.checkNotNullExpressionValue(topicsManager, "get(context)");
        super(topicsManager);
    }

    @Override // defpackage.rfg
    @dza
    public GetTopicsRequest convertRequest$ads_adservices_release(@dza ys6 ys6Var) {
        t08.checkNotNullParameter(ys6Var, "request");
        return dt6.a.convertRequestWithRecordObservation$ads_adservices_release(ys6Var);
    }
}
