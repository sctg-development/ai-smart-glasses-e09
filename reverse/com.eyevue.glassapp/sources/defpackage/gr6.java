package defpackage;

import android.adservices.adselection.GetAdSelectionDataRequest;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@s55.a
public final class gr6 {

    @dza
    public final ch a;

    @k1b
    public final Uri b;

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    public static final class a {

        @dza
        public static final C0379a a = new C0379a(null);

        /* JADX INFO: renamed from: gr6$a$a, reason: collision with other inner class name */
        public static final class C0379a {
            public /* synthetic */ C0379a(oo3 oo3Var) {
                this();
            }

            @dza
            public final GetAdSelectionDataRequest convertGetAdSelectionDataRequest(@dza gr6 gr6Var) {
                t08.checkNotNullParameter(gr6Var, "request");
                GetAdSelectionDataRequest getAdSelectionDataRequestBuild = fr6.a().setSeller(gr6Var.getSeller().convertToAdServices$ads_adservices_release()).build();
                t08.checkNotNullExpressionValue(getAdSelectionDataRequestBuild, "Builder()\n              …                 .build()");
                return getAdSelectionDataRequestBuild;
            }

            private C0379a() {
            }
        }

        private a() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 12), @umd(extension = 31, version = 12)})
    public static final class b {

        @dza
        public static final a a = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final GetAdSelectionDataRequest convertGetAdSelectionDataRequest(@dza gr6 gr6Var) {
                t08.checkNotNullParameter(gr6Var, "request");
                GetAdSelectionDataRequest getAdSelectionDataRequestBuild = fr6.a().setSeller(gr6Var.getSeller().convertToAdServices$ads_adservices_release()).setCoordinatorOriginUri(gr6Var.getCoordinatorOriginUri()).build();
                t08.checkNotNullExpressionValue(getAdSelectionDataRequestBuild, "Builder()\n              …                 .build()");
                return getAdSelectionDataRequestBuild;
            }

            private a() {
            }
        }

        private b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    public gr6(@dza ch chVar) {
        this(chVar, null, 2, 0 == true ? 1 : 0);
        t08.checkNotNullParameter(chVar, "seller");
    }

    @s55.c
    public static /* synthetic */ void getCoordinatorOriginUri$annotations() {
    }

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    @dza
    @fpd({fpd.a.LIBRARY})
    @nrf({"NewApi"})
    public final GetAdSelectionDataRequest convertToAdServices$ads_adservices_release() {
        ah ahVar = ah.a;
        return (ahVar.adServicesVersion() >= 12 || ahVar.extServicesVersionS() >= 12) ? b.a.convertGetAdSelectionDataRequest(this) : a.a.convertGetAdSelectionDataRequest(this);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr6)) {
            return false;
        }
        gr6 gr6Var = (gr6) obj;
        return t08.areEqual(this.a, gr6Var.a) && t08.areEqual(this.b, gr6Var.b);
    }

    @k1b
    public final Uri getCoordinatorOriginUri() {
        return this.b;
    }

    @dza
    public final ch getSeller() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return iHashCode + (uri != null ? uri.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "GetAdSelectionDataRequest: seller=" + this.a + ", coordinatorOriginUri=" + this.b;
    }

    @gb8
    public gr6(@dza ch chVar, @k1b Uri uri) {
        t08.checkNotNullParameter(chVar, "seller");
        this.a = chVar;
        this.b = uri;
    }

    public /* synthetic */ gr6(ch chVar, Uri uri, int i, oo3 oo3Var) {
        this(chVar, (i & 2) != 0 ? null : uri);
    }
}
