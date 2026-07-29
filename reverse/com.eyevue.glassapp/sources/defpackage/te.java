package defpackage;

import android.adservices.common.AdData;
import android.net.Uri;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ClassVerificationFailure"})
public final class te {

    @dza
    public final Uri a;

    @dza
    public final String b;

    @dza
    public final Set<Integer> c;

    @k1b
    public final xe d;

    @k1b
    public final String e;

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    public static final class a {

        @dza
        public static final C0690a a = new C0690a(null);

        /* JADX INFO: renamed from: te$a$a, reason: collision with other inner class name */
        public static final class C0690a {
            public /* synthetic */ C0690a(oo3 oo3Var) {
                this();
            }

            @dza
            public final AdData convertAdData(@dza te teVar) {
                t08.checkNotNullParameter(teVar, "adData");
                AdData.Builder adCounterKeys = se.a().setMetadata(teVar.getMetadata()).setRenderUri(teVar.getRenderUri()).setAdCounterKeys(teVar.getAdCounterKeys());
                xe adFilters = teVar.getAdFilters();
                AdData adDataBuild = adCounterKeys.setAdFilters(adFilters != null ? adFilters.convertToAdServices$ads_adservices_release() : null).setAdRenderId(teVar.getAdRenderId()).build();
                t08.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …                 .build()");
                return adDataBuild;
            }

            private C0690a() {
            }
        }

        private a() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    public static final class b {

        @dza
        public static final a a = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final AdData convertAdData(@dza te teVar) {
                t08.checkNotNullParameter(teVar, "adData");
                if (!teVar.getAdCounterKeys().isEmpty()) {
                    Log.w("AdData", "adCounterKeys is ignored. Min version to use adCounterKeys is API 33 ext 8 or API 31/32 ext 9");
                }
                if (teVar.getAdFilters() != null) {
                    Log.w("AdData", "adFilters is ignored. Min version to use adFilters is API 33 ext 8 or API 31/32 ext 9");
                }
                if (teVar.getAdRenderId() != null) {
                    Log.w("AdData", "adRenderId is ignored. Min version to use adRenderId is API 31 ext 10");
                }
                AdData adDataBuild = se.a().setMetadata(teVar.getMetadata()).setRenderUri(teVar.getRenderUri()).build();
                t08.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …                 .build()");
                return adDataBuild;
            }

            private a() {
            }
        }

        private b() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    public static final class c {

        @dza
        public static final a a = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final AdData convertAdData(@dza te teVar) {
                t08.checkNotNullParameter(teVar, "adData");
                if (teVar.getAdRenderId() != null) {
                    Log.w("AdData", "adRenderId is ignored. Min version to use adRenderId is API 31 ext 10");
                }
                AdData.Builder adCounterKeys = se.a().setMetadata(teVar.getMetadata()).setRenderUri(teVar.getRenderUri()).setAdCounterKeys(teVar.getAdCounterKeys());
                xe adFilters = teVar.getAdFilters();
                AdData adDataBuild = adCounterKeys.setAdFilters(adFilters != null ? adFilters.convertToAdServices$ads_adservices_release() : null).build();
                t08.checkNotNullExpressionValue(adDataBuild, "Builder()\n              …                 .build()");
                return adDataBuild;
            }

            private a() {
            }
        }

        private c() {
        }
    }

    @s55.a
    public te(@dza Uri uri, @dza String str, @dza Set<Integer> set, @k1b xe xeVar, @k1b String str2) {
        t08.checkNotNullParameter(uri, "renderUri");
        t08.checkNotNullParameter(str, "metadata");
        t08.checkNotNullParameter(set, "adCounterKeys");
        this.a = uri;
        this.b = str;
        this.c = set;
        this.d = xeVar;
        this.e = str2;
    }

    @dza
    @fpd({fpd.a.LIBRARY})
    @nrf({"NewApi"})
    public final AdData convertToAdServices$ads_adservices_release() {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() >= 10 || ahVar.extServicesVersionS() >= 10) {
            return a.a.convertAdData(this);
        }
        return (ahVar.adServicesVersion() >= 8 || ahVar.extServicesVersionS() >= 9) ? c.a.convertAdData(this) : b.a.convertAdData(this);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te)) {
            return false;
        }
        te teVar = (te) obj;
        return t08.areEqual(this.a, teVar.a) && t08.areEqual(this.b, teVar.b) && t08.areEqual(this.c, teVar.c) && t08.areEqual(this.d, teVar.d) && t08.areEqual(this.e, teVar.e);
    }

    @dza
    public final Set<Integer> getAdCounterKeys() {
        return this.c;
    }

    @k1b
    public final xe getAdFilters() {
        return this.d;
    }

    @k1b
    public final String getAdRenderId() {
        return this.e;
    }

    @dza
    public final String getMetadata() {
        return this.b;
    }

    @dza
    public final Uri getRenderUri() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        xe xeVar = this.d;
        int iHashCode2 = (iHashCode + (xeVar != null ? xeVar.hashCode() : 0)) * 31;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "AdData: renderUri=" + this.a + ", metadata='" + this.b + "', adCounterKeys=" + this.c + ", adFilters=" + this.d + ", adRenderId=" + this.e;
    }

    public /* synthetic */ te(Uri uri, String str, Set set, xe xeVar, String str2, int i, oo3 oo3Var) {
        this(uri, str, (i & 4) != 0 ? vne.emptySet() : set, (i & 8) != 0 ? null : xeVar, (i & 16) != 0 ? null : str2);
    }

    public /* synthetic */ te(Uri uri, String str, Set set, xe xeVar, int i, oo3 oo3Var) {
        this(uri, str, (i & 4) != 0 ? vne.emptySet() : set, (i & 8) != 0 ? null : xeVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @s55.d
    public te(@dza Uri uri, @dza String str, @dza Set<Integer> set, @k1b xe xeVar) {
        this(uri, str, set, xeVar, null);
        t08.checkNotNullParameter(uri, "renderUri");
        t08.checkNotNullParameter(str, "metadata");
        t08.checkNotNullParameter(set, "adCounterKeys");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public te(@dza Uri uri, @dza String str) {
        this(uri, str, vne.emptySet(), null);
        t08.checkNotNullParameter(uri, "renderUri");
        t08.checkNotNullParameter(str, "metadata");
    }
}
