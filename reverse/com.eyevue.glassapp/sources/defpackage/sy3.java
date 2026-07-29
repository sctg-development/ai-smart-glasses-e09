package defpackage;

import android.adservices.measurement.DeletionRequest;
import android.net.Uri;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@smd(26)
public final class sy3 {

    @dza
    public static final b g = new b(null);
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 0;
    public static final int k = 1;
    public final int a;
    public final int b;

    @dza
    public final Instant c;

    @dza
    public final Instant d;

    @dza
    public final List<Uri> e;

    @dza
    public final List<Uri> f;

    @p9f({"SMAP\nDeletionRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeletionRequest.kt\nandroidx/privacysandbox/ads/adservices/measurement/DeletionRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1#2:207\n*E\n"})
    @smd(26)
    public static final class a {
        public final int a;
        public final int b;

        @dza
        public Instant c;

        @dza
        public Instant d;

        @dza
        public List<? extends Uri> e;

        @dza
        public List<? extends Uri> f;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
            Instant instant = Instant.MIN;
            t08.checkNotNullExpressionValue(instant, "MIN");
            this.c = instant;
            Instant instant2 = Instant.MAX;
            t08.checkNotNullExpressionValue(instant2, "MAX");
            this.d = instant2;
            this.e = t82.emptyList();
            this.f = t82.emptyList();
        }

        @dza
        public final sy3 build() {
            return new sy3(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @dza
        public final a setDomainUris(@dza List<? extends Uri> list) {
            t08.checkNotNullParameter(list, "domainUris");
            this.e = list;
            return this;
        }

        @dza
        public final a setEnd(@dza Instant instant) {
            t08.checkNotNullParameter(instant, "end");
            this.d = instant;
            return this;
        }

        @dza
        public final a setOriginUris(@dza List<? extends Uri> list) {
            t08.checkNotNullParameter(list, "originUris");
            this.f = list;
            return this;
        }

        @dza
        public final a setStart(@dza Instant instant) {
            t08.checkNotNullParameter(instant, "start");
            this.c = instant;
            return this;
        }
    }

    public static final class b {

        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        @aqd(mz.SOURCE)
        public @interface a {
        }

        /* JADX INFO: renamed from: sy3$b$b, reason: collision with other inner class name */
        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        @aqd(mz.SOURCE)
        public @interface InterfaceC0659b {
        }

        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sy3(int i2, int i3, @dza Instant instant, @dza Instant instant2, @dza List<? extends Uri> list, @dza List<? extends Uri> list2) {
        t08.checkNotNullParameter(instant, "start");
        t08.checkNotNullParameter(instant2, "end");
        t08.checkNotNullParameter(list, "domainUris");
        t08.checkNotNullParameter(list2, "originUris");
        this.a = i2;
        this.b = i3;
        this.c = instant;
        this.d = instant2;
        this.e = list;
        this.f = list2;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    @nrf({"ClassVerificationFailure", "NewApi"})
    public final DeletionRequest convertToAdServices$ads_adservices_release() {
        DeletionRequest deletionRequestBuild = ry3.a().setDeletionMode(this.a).setMatchBehavior(this.b).setStart(this.c).setEnd(this.d).setDomainUris(this.e).setOriginUris(this.f).build();
        t08.checkNotNullExpressionValue(deletionRequestBuild, "Builder()\n            .s…ris)\n            .build()");
        return deletionRequestBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy3)) {
            return false;
        }
        sy3 sy3Var = (sy3) obj;
        return this.a == sy3Var.a && t08.areEqual(new HashSet(this.e), new HashSet(sy3Var.e)) && t08.areEqual(new HashSet(this.f), new HashSet(sy3Var.f)) && t08.areEqual(this.c, sy3Var.c) && t08.areEqual(this.d, sy3Var.d) && this.b == sy3Var.b;
    }

    public final int getDeletionMode() {
        return this.a;
    }

    @dza
    public final List<Uri> getDomainUris() {
        return this.e;
    }

    @dza
    public final Instant getEnd() {
        return this.d;
    }

    public final int getMatchBehavior() {
        return this.b;
    }

    @dza
    public final List<Uri> getOriginUris() {
        return this.f;
    }

    @dza
    public final Instant getStart() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.a) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + Integer.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "DeletionRequest { DeletionMode=" + (this.a == 0 ? "DELETION_MODE_ALL" : "DELETION_MODE_EXCLUDE_INTERNAL_DATA") + ", MatchBehavior=" + (this.b == 0 ? "MATCH_BEHAVIOR_DELETE" : "MATCH_BEHAVIOR_PRESERVE") + ", Start=" + this.c + ", End=" + this.d + ", DomainUris=" + this.e + ", OriginUris=" + this.f + " }";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ sy3(int i2, int i3, Instant instant, Instant instant2, List list, List list2, int i4, oo3 oo3Var) {
        if ((i4 & 4) != 0) {
            instant = Instant.MIN;
            t08.checkNotNullExpressionValue(instant, "MIN");
        }
        Instant instant3 = instant;
        if ((i4 & 8) != 0) {
            instant2 = Instant.MAX;
            t08.checkNotNullExpressionValue(instant2, "MAX");
        }
        this(i2, i3, instant3, instant2, (i4 & 16) != 0 ? t82.emptyList() : list, (i4 & 32) != 0 ? t82.emptyList() : list2);
    }
}
