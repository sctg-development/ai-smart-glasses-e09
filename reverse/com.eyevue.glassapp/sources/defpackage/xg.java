package defpackage;

import android.adservices.adselection.AdSelectionOutcome;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ClassVerificationFailure"})
public final class xg {

    @dza
    public static final a c = new a(null);

    @dza
    @cb8
    public static final xg d;
    public final long a;

    @dza
    public final Uri b;

    @s55.a
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @s55.a
        public static /* synthetic */ void getNO_OUTCOME$annotations() {
        }

        private a() {
        }
    }

    static {
        Uri uri = Uri.EMPTY;
        t08.checkNotNullExpressionValue(uri, "EMPTY");
        d = new xg(0L, uri);
    }

    public xg(long j, @dza Uri uri) {
        t08.checkNotNullParameter(uri, "renderUri");
        this.a = j;
        this.b = uri;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg)) {
            return false;
        }
        xg xgVar = (xg) obj;
        return this.a == xgVar.a && t08.areEqual(this.b, xgVar.b);
    }

    public final long getAdSelectionId() {
        return this.a;
    }

    @dza
    public final Uri getRenderUri() {
        return this.b;
    }

    @s55.a
    public final boolean hasOutcome() {
        return !t08.areEqual(this, d);
    }

    public int hashCode() {
        return (Long.hashCode(this.a) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "AdSelectionOutcome: adSelectionId=" + this.a + ", renderUri=" + this.b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @fpd({fpd.a.LIBRARY})
    public xg(@dza AdSelectionOutcome adSelectionOutcome) {
        t08.checkNotNullParameter(adSelectionOutcome, "response");
        long adSelectionId = adSelectionOutcome.getAdSelectionId();
        Uri renderUri = adSelectionOutcome.getRenderUri();
        t08.checkNotNullExpressionValue(renderUri, "response.renderUri");
        this(adSelectionId, renderUri);
    }
}
