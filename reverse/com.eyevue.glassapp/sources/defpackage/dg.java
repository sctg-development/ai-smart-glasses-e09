package defpackage;

import android.adservices.adselection.AdSelectionFromOutcomesConfig;
import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@s55.a
public final class dg {

    @dza
    public final ch a;

    @dza
    public final List<Long> b;

    @dza
    public final zg c;

    @dza
    public Uri d;

    public dg(@dza ch chVar, @dza List<Long> list, @dza zg zgVar, @dza Uri uri) {
        t08.checkNotNullParameter(chVar, "seller");
        t08.checkNotNullParameter(list, "adSelectionIds");
        t08.checkNotNullParameter(zgVar, "adSelectionSignals");
        t08.checkNotNullParameter(uri, "selectionLogicUri");
        this.a = chVar;
        this.b = list;
        this.c = zgVar;
        this.d = uri;
    }

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final AdSelectionFromOutcomesConfig convertToAdServices$ads_adservices_release() {
        AdSelectionFromOutcomesConfig adSelectionFromOutcomesConfigBuild = cg.a().setSelectionSignals(this.c.convertToAdServices$ads_adservices_release()).setAdSelectionIds(this.b).setSelectionLogicUri(this.d).setSeller(this.a.convertToAdServices$ads_adservices_release()).build();
        t08.checkNotNullExpressionValue(adSelectionFromOutcomesConfigBuild, "Builder()\n            .s…s())\n            .build()");
        return adSelectionFromOutcomesConfigBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg)) {
            return false;
        }
        dg dgVar = (dg) obj;
        return t08.areEqual(this.a, dgVar.a) && t08.areEqual(this.b, dgVar.b) && t08.areEqual(this.c, dgVar.c) && t08.areEqual(this.d, dgVar.d);
    }

    @dza
    public final List<Long> getAdSelectionIds() {
        return this.b;
    }

    @dza
    public final zg getAdSelectionSignals() {
        return this.c;
    }

    @dza
    public final Uri getSelectionLogicUri() {
        return this.d;
    }

    @dza
    public final ch getSeller() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final void setSelectionLogicUri(@dza Uri uri) {
        t08.checkNotNullParameter(uri, "<set-?>");
        this.d = uri;
    }

    @dza
    public String toString() {
        return "AdSelectionFromOutcomesConfig: seller=" + this.a + ", adSelectionIds='" + this.b + "', adSelectionSignals=" + this.c + ", selectionLogicUri=" + this.d;
    }
}
