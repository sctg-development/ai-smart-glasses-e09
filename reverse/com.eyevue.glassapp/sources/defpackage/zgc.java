package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@u55
public final class zgc {
    public static final int c = 8;

    @k1b
    public final Uri a;

    @dza
    public final Bundle b;

    public zgc(@k1b Uri uri, @dza Bundle bundle) {
        this.a = uri;
        this.b = bundle;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgc)) {
            return false;
        }
        zgc zgcVar = (zgc) obj;
        return t08.areEqual(this.a, zgcVar.a) && t08.areEqual(this.b, zgcVar.b);
    }

    @dza
    public final Bundle getExtras() {
        return this.b;
    }

    @k1b
    public final Uri getLinkUri() {
        return this.a;
    }

    public int hashCode() {
        Uri uri = this.a;
        return ((uri != null ? uri.hashCode() : 0) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "PlatformTransferableContent(linkUri=" + this.a + ", extras=" + this.b + ')';
    }
}
