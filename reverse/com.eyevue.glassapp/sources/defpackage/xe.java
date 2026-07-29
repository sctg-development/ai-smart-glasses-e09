package defpackage;

import android.adservices.common.AdFilters;

/* JADX INFO: loaded from: classes3.dex */
@s55.d
public final class xe {

    @k1b
    public final gl6 a;

    public xe(@k1b gl6 gl6Var) {
        this.a = gl6Var;
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final AdFilters convertToAdServices$ads_adservices_release() {
        AdFilters.Builder builderA = we.a();
        gl6 gl6Var = this.a;
        AdFilters adFiltersBuild = builderA.setFrequencyCapFilters(gl6Var != null ? gl6Var.convertToAdServices$ads_adservices_release() : null).build();
        t08.checkNotNullExpressionValue(adFiltersBuild, "Builder()\n            .s…s())\n            .build()");
        return adFiltersBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xe) {
            return t08.areEqual(this.a, ((xe) obj).a);
        }
        return false;
    }

    @k1b
    public final gl6 getFrequencyCapFilters() {
        return this.a;
    }

    public int hashCode() {
        gl6 gl6Var = this.a;
        if (gl6Var != null) {
            return gl6Var.hashCode();
        }
        return 0;
    }

    @dza
    public String toString() {
        return "AdFilters: frequencyCapFilters=" + this.a;
    }
}
