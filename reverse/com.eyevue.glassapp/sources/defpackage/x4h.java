package defpackage;

import android.adservices.adselection.UpdateAdCounterHistogramRequest;

/* JADX INFO: loaded from: classes3.dex */
@s55.d
public final class x4h {
    public final long a;
    public final int b;

    @dza
    public final ch c;

    public x4h(long j, int i, @dza ch chVar) {
        t08.checkNotNullParameter(chVar, "callerAdTech");
        this.a = j;
        this.b = i;
        this.c = chVar;
        if (i == 0) {
            throw new IllegalArgumentException("Win event types cannot be manually updated.");
        }
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalArgumentException("Ad event type must be one of AD_EVENT_TYPE_IMPRESSION, AD_EVENT_TYPE_VIEW, or AD_EVENT_TYPE_CLICK");
        }
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    @dza
    @fpd({fpd.a.LIBRARY})
    public final UpdateAdCounterHistogramRequest convertToAdServices$ads_adservices_release() {
        w4h.a();
        UpdateAdCounterHistogramRequest updateAdCounterHistogramRequestBuild = v4h.a(this.a, this.b, this.c.convertToAdServices$ads_adservices_release()).build();
        t08.checkNotNullExpressionValue(updateAdCounterHistogramRequestBuild, "Builder(\n               …   )\n            .build()");
        return updateAdCounterHistogramRequestBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x4h)) {
            return false;
        }
        x4h x4hVar = (x4h) obj;
        return this.a == x4hVar.a && this.b == x4hVar.b && t08.areEqual(this.c, x4hVar.c);
    }

    public final int getAdEventType() {
        return this.b;
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    @dza
    public final ch getCallerAdTech() {
        return this.c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        String str;
        int i = this.b;
        if (i == 0) {
            str = "AD_EVENT_TYPE_WIN";
        } else if (i == 1) {
            str = "AD_EVENT_TYPE_IMPRESSION";
        } else if (i != 2) {
            str = i != 3 ? "Invalid ad event type" : "AD_EVENT_TYPE_CLICK";
        } else {
            str = "AD_EVENT_TYPE_VIEW";
        }
        return "UpdateAdCounterHistogramRequest: adSelectionId=" + this.a + ", adEventType=" + str + ", callerAdTech=" + this.c;
    }
}
