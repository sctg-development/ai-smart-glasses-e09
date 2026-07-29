package defpackage;

import android.adservices.common.AdTechIdentifier;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ClassVerificationFailure"})
public final class ch {

    @dza
    public final String a;

    public ch(@dza String str) {
        t08.checkNotNullParameter(str, "identifier");
        this.a = str;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final AdTechIdentifier convertToAdServices$ads_adservices_release() {
        AdTechIdentifier adTechIdentifierFromString = AdTechIdentifier.fromString(this.a);
        t08.checkNotNullExpressionValue(adTechIdentifierFromString, "fromString(identifier)");
        return adTechIdentifierFromString;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ch) {
            return t08.areEqual(this.a, ((ch) obj).a);
        }
        return false;
    }

    @dza
    public final String getIdentifier() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return String.valueOf(this.a);
    }
}
