package defpackage;

import android.adservices.common.AdSelectionSignals;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ClassVerificationFailure"})
public final class zg {

    @dza
    public final String a;

    public zg(@dza String str) {
        t08.checkNotNullParameter(str, "signals");
        this.a = str;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final AdSelectionSignals convertToAdServices$ads_adservices_release() {
        AdSelectionSignals adSelectionSignalsFromString = AdSelectionSignals.fromString(this.a);
        t08.checkNotNullExpressionValue(adSelectionSignalsFromString, "fromString(signals)");
        return adSelectionSignalsFromString;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zg) {
            return t08.areEqual(this.a, ((zg) obj).a);
        }
        return false;
    }

    @dza
    public final String getSignals() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "AdSelectionSignals: " + this.a;
    }
}
