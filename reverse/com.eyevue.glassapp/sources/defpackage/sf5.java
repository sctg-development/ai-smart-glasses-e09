package defpackage;

import android.adservices.customaudience.FetchAndJoinCustomAudienceRequest;
import android.net.Uri;
import java.time.Instant;

/* JADX INFO: loaded from: classes3.dex */
@s55.a
public final class sf5 {

    @dza
    public final Uri a;

    @k1b
    public final String b;

    @k1b
    public final Instant c;

    @k1b
    public final Instant d;

    @k1b
    public final zg e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public sf5(@dza Uri uri) {
        this(uri, null, null, null, null, 30, null);
        t08.checkNotNullParameter(uri, "fetchUri");
    }

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final FetchAndJoinCustomAudienceRequest convertToAdServices$ads_adservices_release() {
        rf5.a();
        FetchAndJoinCustomAudienceRequest.Builder expirationTime = qf5.a(this.a).setName(this.b).setActivationTime(this.c).setExpirationTime(this.d);
        zg zgVar = this.e;
        FetchAndJoinCustomAudienceRequest fetchAndJoinCustomAudienceRequestBuild = expirationTime.setUserBiddingSignals(zgVar != null ? zgVar.convertToAdServices$ads_adservices_release() : null).build();
        t08.checkNotNullExpressionValue(fetchAndJoinCustomAudienceRequestBuild, "Builder(fetchUri)\n      …s())\n            .build()");
        return fetchAndJoinCustomAudienceRequestBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf5)) {
            return false;
        }
        sf5 sf5Var = (sf5) obj;
        return t08.areEqual(this.a, sf5Var.a) && t08.areEqual(this.b, sf5Var.b) && t08.areEqual(this.c, sf5Var.c) && t08.areEqual(this.d, sf5Var.d) && t08.areEqual(this.e, sf5Var.e);
    }

    @k1b
    public final Instant getActivationTime() {
        return this.c;
    }

    @k1b
    public final Instant getExpirationTime() {
        return this.d;
    }

    @dza
    public final Uri getFetchUri() {
        return this.a;
    }

    @k1b
    public final String getName() {
        return this.b;
    }

    @k1b
    public final zg getUserBiddingSignals() {
        return this.e;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Instant instant = this.c;
        int iHashCode3 = (iHashCode2 + (instant != null ? instant.hashCode() : 0)) * 31;
        Instant instant2 = this.d;
        int iHashCode4 = (iHashCode3 + (instant2 != null ? instant2.hashCode() : 0)) * 31;
        zg zgVar = this.e;
        return iHashCode4 + (zgVar != null ? zgVar.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "FetchAndJoinCustomAudienceRequest: fetchUri=" + this.a + ", name=" + this.b + ", activationTime=" + this.c + ", expirationTime=" + this.d + ", userBiddingSignals=" + this.e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public sf5(@dza Uri uri, @k1b String str) {
        this(uri, str, null, null, null, 28, null);
        t08.checkNotNullParameter(uri, "fetchUri");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public sf5(@dza Uri uri, @k1b String str, @k1b Instant instant) {
        this(uri, str, instant, null, null, 24, null);
        t08.checkNotNullParameter(uri, "fetchUri");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public sf5(@dza Uri uri, @k1b String str, @k1b Instant instant, @k1b Instant instant2) {
        this(uri, str, instant, instant2, null, 16, null);
        t08.checkNotNullParameter(uri, "fetchUri");
    }

    @gb8
    public sf5(@dza Uri uri, @k1b String str, @k1b Instant instant, @k1b Instant instant2, @k1b zg zgVar) {
        t08.checkNotNullParameter(uri, "fetchUri");
        this.a = uri;
        this.b = str;
        this.c = instant;
        this.d = instant2;
        this.e = zgVar;
    }

    public /* synthetic */ sf5(Uri uri, String str, Instant instant, Instant instant2, zg zgVar, int i, oo3 oo3Var) {
        this(uri, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : instant, (i & 8) != 0 ? null : instant2, (i & 16) != 0 ? null : zgVar);
    }
}
