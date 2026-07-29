package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
@umd(extension = 31, version = 9)
@nrf({"NewApi", "ClassVerificationFailure"})
public final class ty9 extends ez9 {
    /* JADX WARN: Illegal instructions before constructor call */
    public ty9(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        MeasurementManager measurementManager = MeasurementManager.get(context);
        t08.checkNotNullExpressionValue(measurementManager, "get(context)");
        super(measurementManager);
    }
}
