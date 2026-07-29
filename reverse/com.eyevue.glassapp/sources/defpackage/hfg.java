package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 11)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class hfg extends rfg {
    /* JADX WARN: Illegal instructions before constructor call */
    public hfg(@dza Context context) {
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

    @Override // defpackage.rfg
    @s55.b
    @dza
    public et6 convertResponse$ads_adservices_release(@dza GetTopicsResponse getTopicsResponse) {
        t08.checkNotNullParameter(getTopicsResponse, "response");
        return pt6.a.convertResponseWithEncryptedTopics$ads_adservices_release(getTopicsResponse);
    }
}
