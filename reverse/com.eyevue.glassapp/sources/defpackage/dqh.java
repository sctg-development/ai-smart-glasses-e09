package defpackage;

import android.adservices.measurement.WebSourceRegistrationRequest;
import android.net.Uri;
import android.view.InputEvent;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class dqh {

    @dza
    public final List<vph> a;

    @dza
    public final Uri b;

    @k1b
    public final InputEvent c;

    @k1b
    public final Uri d;

    @k1b
    public final Uri e;

    @k1b
    public final Uri f;

    @p9f({"SMAP\nWebSourceRegistrationRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSourceRegistrationRequest.kt\nandroidx/privacysandbox/ads/adservices/measurement/WebSourceRegistrationRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
    public static final class a {

        @dza
        public final List<vph> a;

        @dza
        public final Uri b;

        @k1b
        public InputEvent c;

        @k1b
        public Uri d;

        @k1b
        public Uri e;

        @k1b
        public Uri f;

        public a(@dza List<vph> list, @dza Uri uri) {
            t08.checkNotNullParameter(list, "webSourceParams");
            t08.checkNotNullParameter(uri, "topOriginUri");
            this.a = list;
            this.b = uri;
        }

        @dza
        public final dqh build() {
            return new dqh(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @dza
        public final a setAppDestination(@k1b Uri uri) {
            this.d = uri;
            return this;
        }

        @dza
        public final a setInputEvent(@dza InputEvent inputEvent) {
            t08.checkNotNullParameter(inputEvent, "inputEvent");
            this.c = inputEvent;
            return this;
        }

        @dza
        public final a setVerifiedDestination(@k1b Uri uri) {
            this.f = uri;
            return this;
        }

        @dza
        public final a setWebDestination(@k1b Uri uri) {
            this.e = uri;
            return this;
        }
    }

    public dqh(@dza List<vph> list, @dza Uri uri, @k1b InputEvent inputEvent, @k1b Uri uri2, @k1b Uri uri3, @k1b Uri uri4) {
        t08.checkNotNullParameter(list, "webSourceParams");
        t08.checkNotNullParameter(uri, "topOriginUri");
        this.a = list;
        this.b = uri;
        this.c = inputEvent;
        this.d = uri2;
        this.e = uri3;
        this.f = uri4;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    @nrf({"ClassVerificationFailure", "NewApi"})
    public final WebSourceRegistrationRequest convertToAdServices$ads_adservices_release() {
        cqh.a();
        WebSourceRegistrationRequest webSourceRegistrationRequestBuild = bqh.a(vph.c.convertWebSourceParams$ads_adservices_release(this.a), this.b).setWebDestination(this.e).setAppDestination(this.d).setInputEvent(this.c).setVerifiedDestination(this.f).build();
        t08.checkNotNullExpressionValue(webSourceRegistrationRequestBuild, "Builder(\n               …ion)\n            .build()");
        return webSourceRegistrationRequestBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dqh)) {
            return false;
        }
        dqh dqhVar = (dqh) obj;
        return t08.areEqual(this.a, dqhVar.a) && t08.areEqual(this.e, dqhVar.e) && t08.areEqual(this.d, dqhVar.d) && t08.areEqual(this.b, dqhVar.b) && t08.areEqual(this.c, dqhVar.c) && t08.areEqual(this.f, dqhVar.f);
    }

    @k1b
    public final Uri getAppDestination() {
        return this.d;
    }

    @k1b
    public final InputEvent getInputEvent() {
        return this.c;
    }

    @dza
    public final Uri getTopOriginUri() {
        return this.b;
    }

    @k1b
    public final Uri getVerifiedDestination() {
        return this.f;
    }

    @k1b
    public final Uri getWebDestination() {
        return this.e;
    }

    @dza
    public final List<vph> getWebSourceParams() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        InputEvent inputEvent = this.c;
        if (inputEvent != null) {
            iHashCode = (iHashCode * 31) + inputEvent.hashCode();
        }
        Uri uri = this.d;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.e;
        if (uri2 != null) {
            iHashCode = (iHashCode * 31) + uri2.hashCode();
        }
        int iHashCode2 = (iHashCode * 31) + this.b.hashCode();
        InputEvent inputEvent2 = this.c;
        if (inputEvent2 != null) {
            iHashCode2 = (iHashCode2 * 31) + inputEvent2.hashCode();
        }
        Uri uri3 = this.f;
        return uri3 != null ? (iHashCode2 * 31) + uri3.hashCode() : iHashCode2;
    }

    @dza
    public String toString() {
        return "WebSourceRegistrationRequest { " + ("WebSourceParams=[" + this.a + "], TopOriginUri=" + this.b + ", InputEvent=" + this.c + ", AppDestination=" + this.d + ", WebDestination=" + this.e + ", VerifiedDestination=" + this.f) + " }";
    }

    public /* synthetic */ dqh(List list, Uri uri, InputEvent inputEvent, Uri uri2, Uri uri3, Uri uri4, int i, oo3 oo3Var) {
        this(list, uri, (i & 4) != 0 ? null : inputEvent, (i & 8) != 0 ? null : uri2, (i & 16) != 0 ? null : uri3, (i & 32) != 0 ? null : uri4);
    }
}
