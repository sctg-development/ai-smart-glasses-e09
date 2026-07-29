package defpackage;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class qsg {

    @dza
    public final Uri a;

    @dza
    public final List<String> b;

    public qsg(@dza Uri uri, @dza List<String> list) {
        t08.checkNotNullParameter(uri, "trustedBiddingUri");
        t08.checkNotNullParameter(list, "trustedBiddingKeys");
        this.a = uri;
        this.b = list;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qsg)) {
            return false;
        }
        qsg qsgVar = (qsg) obj;
        return t08.areEqual(this.a, qsgVar.a) && t08.areEqual(this.b, qsgVar.b);
    }

    @dza
    public final List<String> getTrustedBiddingKeys() {
        return this.b;
    }

    @dza
    public final Uri getTrustedBiddingUri() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "TrustedBiddingData: trustedBiddingUri=" + this.a + " trustedBiddingKeys=" + this.b;
    }
}
