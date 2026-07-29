package defpackage;

import android.net.Uri;
import java.time.Instant;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ra3 {

    @dza
    public final ch a;

    @dza
    public final String b;

    @dza
    public final Uri c;

    @dza
    public final Uri d;

    @dza
    public final List<te> e;

    @k1b
    public final Instant f;

    @k1b
    public final Instant g;

    @k1b
    public final zg h;

    @k1b
    public final qsg i;

    @p9f({"SMAP\nCustomAudience.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudience.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudience$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n1#2:253\n*E\n"})
    public static final class a {

        @dza
        public ch a;

        @dza
        public String b;

        @dza
        public Uri c;

        @dza
        public Uri d;

        @dza
        public List<te> e;

        @k1b
        public Instant f;

        @k1b
        public Instant g;

        @k1b
        public zg h;

        @k1b
        public qsg i;

        public a(@dza ch chVar, @dza String str, @dza Uri uri, @dza Uri uri2, @dza List<te> list) {
            t08.checkNotNullParameter(chVar, "buyer");
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(uri, "dailyUpdateUri");
            t08.checkNotNullParameter(uri2, "biddingLogicUri");
            t08.checkNotNullParameter(list, "ads");
            this.a = chVar;
            this.b = str;
            this.c = uri;
            this.d = uri2;
            this.e = list;
        }

        @dza
        public final ra3 build() {
            return new ra3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }

        @dza
        public final a setActivationTime(@dza Instant instant) {
            t08.checkNotNullParameter(instant, "activationTime");
            this.f = instant;
            return this;
        }

        @dza
        public final a setAds(@dza List<te> list) {
            t08.checkNotNullParameter(list, "ads");
            this.e = list;
            return this;
        }

        @dza
        public final a setBiddingLogicUri(@dza Uri uri) {
            t08.checkNotNullParameter(uri, "biddingLogicUri");
            this.d = uri;
            return this;
        }

        @dza
        public final a setBuyer(@dza ch chVar) {
            t08.checkNotNullParameter(chVar, "buyer");
            this.a = chVar;
            return this;
        }

        @dza
        public final a setDailyUpdateUri(@dza Uri uri) {
            t08.checkNotNullParameter(uri, "dailyUpdateUri");
            this.c = uri;
            return this;
        }

        @dza
        public final a setExpirationTime(@dza Instant instant) {
            t08.checkNotNullParameter(instant, "expirationTime");
            this.g = instant;
            return this;
        }

        @dza
        public final a setName(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            this.b = str;
            return this;
        }

        @dza
        public final a setTrustedBiddingData(@dza qsg qsgVar) {
            t08.checkNotNullParameter(qsgVar, "trustedBiddingSignals");
            this.i = qsgVar;
            return this;
        }

        @dza
        public final a setUserBiddingSignals(@dza zg zgVar) {
            t08.checkNotNullParameter(zgVar, "userBiddingSignals");
            this.h = zgVar;
            return this;
        }
    }

    public ra3(@dza ch chVar, @dza String str, @dza Uri uri, @dza Uri uri2, @dza List<te> list, @k1b Instant instant, @k1b Instant instant2, @k1b zg zgVar, @k1b qsg qsgVar) {
        t08.checkNotNullParameter(chVar, "buyer");
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(uri, "dailyUpdateUri");
        t08.checkNotNullParameter(uri2, "biddingLogicUri");
        t08.checkNotNullParameter(list, "ads");
        this.a = chVar;
        this.b = str;
        this.c = uri;
        this.d = uri2;
        this.e = list;
        this.f = instant;
        this.g = instant2;
        this.h = zgVar;
        this.i = qsgVar;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra3)) {
            return false;
        }
        ra3 ra3Var = (ra3) obj;
        return t08.areEqual(this.a, ra3Var.a) && t08.areEqual(this.b, ra3Var.b) && t08.areEqual(this.f, ra3Var.f) && t08.areEqual(this.g, ra3Var.g) && t08.areEqual(this.c, ra3Var.c) && t08.areEqual(this.h, ra3Var.h) && t08.areEqual(this.i, ra3Var.i) && t08.areEqual(this.e, ra3Var.e);
    }

    @k1b
    public final Instant getActivationTime() {
        return this.f;
    }

    @dza
    public final List<te> getAds() {
        return this.e;
    }

    @dza
    public final Uri getBiddingLogicUri() {
        return this.d;
    }

    @dza
    public final ch getBuyer() {
        return this.a;
    }

    @dza
    public final Uri getDailyUpdateUri() {
        return this.c;
    }

    @k1b
    public final Instant getExpirationTime() {
        return this.g;
    }

    @dza
    public final String getName() {
        return this.b;
    }

    @k1b
    public final qsg getTrustedBiddingSignals() {
        return this.i;
    }

    @k1b
    public final zg getUserBiddingSignals() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Instant instant = this.f;
        int iHashCode2 = (iHashCode + (instant != null ? instant.hashCode() : 0)) * 31;
        Instant instant2 = this.g;
        int iHashCode3 = (((iHashCode2 + (instant2 != null ? instant2.hashCode() : 0)) * 31) + this.c.hashCode()) * 31;
        zg zgVar = this.h;
        int iHashCode4 = (iHashCode3 + (zgVar != null ? zgVar.hashCode() : 0)) * 31;
        qsg qsgVar = this.i;
        return ((((iHashCode4 + (qsgVar != null ? qsgVar.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @dza
    public String toString() {
        return "CustomAudience: buyer=" + this.d + ", name=" + this.b + ", activationTime=" + this.f + ", expirationTime=" + this.g + ", dailyUpdateUri=" + this.c + ", userBiddingSignals=" + this.h + ", trustedBiddingSignals=" + this.i + ", biddingLogicUri=" + this.d + ", ads=" + this.e;
    }

    public /* synthetic */ ra3(ch chVar, String str, Uri uri, Uri uri2, List list, Instant instant, Instant instant2, zg zgVar, qsg qsgVar, int i, oo3 oo3Var) {
        this(chVar, str, uri, uri2, list, (i & 32) != 0 ? null : instant, (i & 64) != 0 ? null : instant2, (i & 128) != 0 ? null : zgVar, (i & 256) != 0 ? null : qsgVar);
    }
}
