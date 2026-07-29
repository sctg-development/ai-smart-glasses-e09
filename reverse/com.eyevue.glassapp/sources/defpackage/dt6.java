package defpackage;

import android.adservices.topics.GetTopicsRequest;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@nrf({"ClassVerificationFailure"})
public final class dt6 {

    @dza
    public static final dt6 a = new dt6();

    private dt6() {
    }

    @umd.a({@umd(extension = 1000000, version = 5), @umd(extension = 31, version = 9)})
    @dza
    public final GetTopicsRequest convertRequestWithRecordObservation$ads_adservices_release(@dza ys6 ys6Var) {
        t08.checkNotNullParameter(ys6Var, "request");
        GetTopicsRequest getTopicsRequestBuild = ct6.a().setAdsSdkName(ys6Var.getAdsSdkName()).setShouldRecordObservation(ys6Var.shouldRecordObservation()).build();
        t08.checkNotNullExpressionValue(getTopicsRequestBuild, "Builder()\n            .s…ion)\n            .build()");
        return getTopicsRequestBuild;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    public final GetTopicsRequest convertRequestWithoutRecordObservation$ads_adservices_release(@dza ys6 ys6Var) {
        t08.checkNotNullParameter(ys6Var, "request");
        GetTopicsRequest getTopicsRequestBuild = ct6.a().setAdsSdkName(ys6Var.getAdsSdkName()).build();
        t08.checkNotNullExpressionValue(getTopicsRequestBuild, "Builder()\n            .s…ame)\n            .build()");
        return getTopicsRequestBuild;
    }
}
